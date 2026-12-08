package com.hexaware.day17.order;
import com.hexaware.day17.common.ConnectionFactory;
import java.sql.*;
import java.util.concurrent.*;
public class OrderDemo {
 public static void main(String[] args) throws Exception {
  var dao=new OrderDao(ConnectionFactory.dataSource());
  try { long id=dao.placeOrder(1,2); System.out.println("Placed order "+id); }
  catch(InsufficientStockException e){System.out.println("Rollback evidence: "+e.getMessage());}
  // Safe concurrent submission: every DAO call checks out its own connection.
  try(var pool=Executors.newFixedThreadPool(10)) {
   var jobs=new java.util.ArrayList<Future<?>>();
   for(int i=0;i<20;i++){ final int n=i; jobs.add(pool.submit(()->{try{long id=dao.placeOrder(1,1);System.out.println("order "+n+" -> "+id);}catch(Exception e){System.out.println("order "+n+" failed: "+e.getMessage());}}));}
   for(var f:jobs) f.get();
  }
  // Java 21 virtual-thread-per-task executor. Connection pool still caps DB concurrency.
  try(var executor=Executors.newVirtualThreadPerTaskExecutor()) {
   var jobs=new java.util.ArrayList<Future<?>>();
   for(int i=0;i<20;i++) jobs.add(executor.submit(()->{try{dao.placeOrder(2,1);}catch(Exception e){System.out.println(e.getMessage());}}));
   for(var f:jobs) f.get();
  }
  System.out.println("View rows: "+dao.viewRows().size());
  demonstrateInjection();
 }
 static void demonstrateInjection() throws SQLException {
  try(Connection c=ConnectionFactory.dataSource().getConnection()) {
   String attacker="' OR '1'='1";
   String unsafe="SELECT id,name FROM learners WHERE name='"+attacker+"'";
   try(Statement st=c.createStatement();ResultSet rs=st.executeQuery(unsafe)){int count=0;while(rs.next())count++;System.out.println("Unsafe concatenated query returned rows: "+count);}
   try(PreparedStatement ps=c.prepareStatement("SELECT id,name FROM learners WHERE name=?")) {
    ps.setString(1,attacker);try(ResultSet rs=ps.executeQuery()){int count=0;while(rs.next())count++;System.out.println("PreparedStatement returned rows: "+count);}
   }
  }
 }
}
