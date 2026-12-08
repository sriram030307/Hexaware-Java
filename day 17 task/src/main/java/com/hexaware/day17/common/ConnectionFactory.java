package com.hexaware.day17.common;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import javax.sql.DataSource;
public final class ConnectionFactory {
 private static final HikariDataSource DS;
 static {
  HikariConfig c = new HikariConfig();
  c.setJdbcUrl(System.getenv().getOrDefault("DB_URL","jdbc:mysql://localhost:3306/hexaware_day17"));
  c.setUsername(System.getenv().getOrDefault("DB_USER","root"));
  c.setPassword(System.getenv().getOrDefault("DB_PASSWORD",""));
  c.setMaximumPoolSize(10); c.setMinimumIdle(2); c.setPoolName("day17-pool");
  DS = new HikariDataSource(c);
 }
 private ConnectionFactory() {}
 public static DataSource dataSource() { return DS; }
}
