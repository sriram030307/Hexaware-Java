package com.hexaware.day17.order;
import javax.sql.DataSource;
import java.sql.*;
import java.util.*;
public class OrderDao {
 private final DataSource ds;
 public OrderDao(DataSource ds) { this.ds=Objects.requireNonNull(ds); }
 public long create(long productId,int qty) throws SQLException {
  String q="INSERT INTO orders(product_id,quantity,status) VALUES(?,?,'CREATED')";
  try(Connection c=ds.getConnection(); PreparedStatement ps=c.prepareStatement(q,Statement.RETURN_GENERATED_KEYS)) {
   ps.setLong(1,productId); ps.setInt(2,qty); ps.executeUpdate();
   try(ResultSet rs=ps.getGeneratedKeys()){ if(rs.next()) return rs.getLong(1); }
  } throw new SQLException("No generated order id");
 }
 public Optional<OrderSummary> findById(long id) throws SQLException {
  String q="SELECT o.id,p.name,o.quantity,o.status,o.created_at FROM orders o JOIN products p ON p.id=o.product_id WHERE o.id=?";
  try(Connection c=ds.getConnection(); PreparedStatement ps=c.prepareStatement(q)) {
   ps.setLong(1,id); try(ResultSet rs=ps.executeQuery()){ return rs.next()?Optional.of(map(rs)):Optional.empty(); }
  }
 }
 public boolean updateStatus(long id,String status) throws SQLException {
  try(Connection c=ds.getConnection(); PreparedStatement ps=c.prepareStatement("UPDATE orders SET status=? WHERE id=?")) {
   ps.setString(1,status); ps.setLong(2,id); return ps.executeUpdate()==1;
  }
 }
 public boolean delete(long id) throws SQLException {
  try(Connection c=ds.getConnection(); PreparedStatement ps=c.prepareStatement("DELETE FROM orders WHERE id=?")) {
   ps.setLong(1,id); return ps.executeUpdate()==1;
  }
 }
 public List<OrderSummary> list() throws SQLException {
  List<OrderSummary> out=new ArrayList<>();
  try(Connection c=ds.getConnection(); PreparedStatement ps=c.prepareStatement("SELECT o.id,p.name,o.quantity,o.status,o.created_at FROM orders o JOIN products p ON p.id=o.product_id ORDER BY o.id"); ResultSet rs=ps.executeQuery()) {
   while(rs.next()) out.add(map(rs));
  } return out;
 }
 public long placeOrder(long productId,int qty) throws SQLException {
  try(Connection c=ds.getConnection(); CallableStatement cs=c.prepareCall("{call sp_place_order(?,?,?,?)}")) {
   cs.setLong(1,productId); cs.setInt(2,qty); cs.registerOutParameter(3,Types.BIGINT); cs.registerOutParameter(4,Types.VARCHAR);
   cs.execute(); String message=cs.getString(4); long id=cs.getLong(3);
   if(!"SUCCESS".equals(message)) throw new InsufficientStockException(message);
   return id;
  }
 }
 public List<OrderSummary> viewRows() throws SQLException {
  List<OrderSummary> rows=new ArrayList<>();
  try(Connection c=ds.getConnection(); PreparedStatement ps=c.prepareStatement("SELECT order_id,product_name,quantity,status,created_at FROM vw_order_summary"); ResultSet rs=ps.executeQuery()) {
   while(rs.next()) rows.add(new OrderSummary(rs.getLong(1),rs.getString(2),rs.getInt(3),rs.getString(4),rs.getTimestamp(5).toLocalDateTime()));
  } return rows;
 }
 private OrderSummary map(ResultSet rs)throws SQLException{return new OrderSummary(rs.getLong(1),rs.getString(2),rs.getInt(3),rs.getString(4),rs.getTimestamp(5).toLocalDateTime());}
}
