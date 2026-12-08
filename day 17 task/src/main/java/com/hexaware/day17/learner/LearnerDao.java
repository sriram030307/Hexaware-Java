package com.hexaware.day17.learner;
import javax.sql.DataSource;import java.sql.*;import java.util.*;
public class LearnerDao {
 public record Learner(long id,String name,int progress){}
 private final DataSource ds; public LearnerDao(DataSource ds){this.ds=ds;}
 public Optional<Learner> find(long id)throws SQLException{try(Connection c=ds.getConnection();PreparedStatement p=c.prepareStatement("SELECT id,name,progress FROM learners WHERE id=?")){p.setLong(1,id);try(ResultSet r=p.executeQuery()){return r.next()?Optional.of(new Learner(r.getLong(1),r.getString(2),r.getInt(3))):Optional.empty();}}}
 public int create(Learner l)throws SQLException{try(Connection c=ds.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO learners(id,name,progress) VALUES(?,?,?)")){p.setLong(1,l.id());p.setString(2,l.name());p.setInt(3,l.progress());return p.executeUpdate();}}
 public int update(Learner l)throws SQLException{try(Connection c=ds.getConnection();PreparedStatement p=c.prepareStatement("UPDATE learners SET name=?,progress=? WHERE id=?")){p.setString(1,l.name());p.setInt(2,l.progress());p.setLong(3,l.id());return p.executeUpdate();}}
 public int delete(long id)throws SQLException{try(Connection c=ds.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM learners WHERE id=?")){p.setLong(1,id);return p.executeUpdate();}}
 public List<Learner> view()throws SQLException{List<Learner> a=new ArrayList<>();try(Connection c=ds.getConnection();PreparedStatement p=c.prepareStatement("SELECT id,name,progress FROM vw_learner_progress");ResultSet r=p.executeQuery()){while(r.next())a.add(new Learner(r.getLong(1),r.getString(2),r.getInt(3)));}return a;}
 public int batchProgress(int increment)throws SQLException{try(Connection c=ds.getConnection();PreparedStatement p=c.prepareStatement("UPDATE learners SET progress=LEAST(100,progress+?)")){for(int i=0;i<500;i++){p.setInt(1,increment);p.addBatch();}int[] counts=p.executeBatch();return counts.length;}}
}
