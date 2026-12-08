package com.hexaware.day17.bank;
import com.hexaware.day17.common.ConnectionFactory;
import java.sql.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.ConcurrentHashMap;
public class BankDemo {
 static class UnsafeBalance { long value; void add(){value++;} }
 static class LockedBalance { long value; synchronized void add(){value++;} }
 public static void main(String[] args)throws Exception {
  int workers=8, loops=100_000; var start=new CountDownLatch(1); var pool=Executors.newFixedThreadPool(workers);
  UnsafeBalance bad=new UnsafeBalance(); LockedBalance good=new LockedBalance(); AtomicLong atomic=new AtomicLong();
  for(int i=0;i<workers;i++) pool.submit(()->{try{start.await();for(int j=0;j<loops;j++){bad.add();good.add();atomic.incrementAndGet();}}catch(InterruptedException e){Thread.currentThread().interrupt();}});
  start.countDown();pool.shutdown();pool.awaitTermination(1,TimeUnit.MINUTES);
  System.out.printf("Expected %,d | unsynchronized %,d | synchronized %,d | AtomicLong %,d%n",(long)workers*loops,bad.value,good.value,atomic.get());
  compareThreads();
  transfer(101,202,1000);
  ConcurrentHashMap<Long,Long> cache=new ConcurrentHashMap<>();
  cache.computeIfAbsent(101,id->{try(Connection c=ConnectionFactory.dataSource().getConnection();PreparedStatement p=c.prepareStatement("SELECT balance FROM accounts WHERE id=?")){p.setLong(1,id);try(ResultSet r=p.executeQuery()){return r.next()?r.getLong(1):null;}}catch(SQLException e){throw new RuntimeException(e);}});
  System.out.println("Cached account 101 balance: "+cache.get(101L));
 }
 static void compareThreads()throws Exception {
  int n=10_000; long t=System.nanoTime();
  try(var e=Executors.newFixedThreadPool(200)){var fs=new java.util.ArrayList<Future<?>>();for(int i=0;i<n;i++)fs.add(e.submit(()->{try{Thread.sleep(2);}catch(InterruptedException x){Thread.currentThread().interrupt();}}));for(var f:fs)f.get();}
  long platform=(System.nanoTime()-t)/1_000_000; t=System.nanoTime();
  try(var e=Executors.newVirtualThreadPerTaskExecutor()){var fs=new java.util.ArrayList<Future<?>>();for(int i=0;i<n;i++)fs.add(e.submit(()->{try{Thread.sleep(2);}catch(InterruptedException x){Thread.currentThread().interrupt();}}));for(var f:fs)f.get();}
  long virtual=(System.nanoTime()-t)/1_000_000;
  System.out.printf("10,000 simulated I/O tasks: platform=%d ms, virtual=%d ms (measure on your machine)%n",platform,virtual);
  System.out.println("Memory: capture before/after with jcmd <pid> GC.heap_info; results depend on JVM, OS and workload.");
 }
 static void transfer(long from,long to,long amount)throws Exception {
  try(Connection c=ConnectionFactory.dataSource().getConnection()){
   c.setAutoCommit(false);
   try(PreparedStatement debit=c.prepareStatement("UPDATE accounts SET balance=balance-? WHERE id=? AND balance>=?");
       PreparedStatement credit=c.prepareStatement("UPDATE accounts SET balance=balance+? WHERE id=?")){
    debit.setLong(1,amount);debit.setLong(2,from);debit.setLong(3,amount);
    if(debit.executeUpdate()!=1)throw new BusinessTransferException("Insufficient funds or source account missing");
    credit.setLong(1,amount);credit.setLong(2,to);
    if(credit.executeUpdate()!=1)throw new BusinessTransferException("Destination account missing");
    c.commit();System.out.println("Transfer committed");
   }catch(Exception ex){c.rollback();throw new BusinessTransferException("Transfer rolled back",ex);}
  }
 }
}
