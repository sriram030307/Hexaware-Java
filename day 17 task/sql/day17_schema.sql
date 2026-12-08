CREATE DATABASE IF NOT EXISTS hexaware_day17;
USE hexaware_day17;
CREATE TABLE IF NOT EXISTS products(id BIGINT PRIMARY KEY, name VARCHAR(100) NOT NULL, stock INT NOT NULL);
CREATE TABLE IF NOT EXISTS orders(id BIGINT AUTO_INCREMENT PRIMARY KEY, product_id BIGINT NOT NULL, quantity INT NOT NULL, status VARCHAR(20) NOT NULL, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, FOREIGN KEY(product_id) REFERENCES products(id));
INSERT INTO products(id,name,stock) VALUES (1,'Keyboard',100),(2,'Mouse',50) ON DUPLICATE KEY UPDATE name=VALUES(name);
CREATE OR REPLACE VIEW vw_order_summary AS
 SELECT o.id AS order_id, p.name AS product_name, o.quantity, o.status, o.created_at
 FROM orders o JOIN products p ON p.id=o.product_id;
DELIMITER //
DROP PROCEDURE IF EXISTS sp_place_order//
CREATE PROCEDURE sp_place_order(IN p_product_id BIGINT, IN p_quantity INT, OUT p_order_id BIGINT, OUT p_message VARCHAR(100))
BEGIN
 DECLARE current_stock INT;
 START TRANSACTION;
 SELECT stock INTO current_stock FROM products WHERE id=p_product_id FOR UPDATE;
 IF current_stock IS NULL OR p_quantity<=0 OR current_stock<p_quantity THEN
   SET p_order_id=NULL; SET p_message='INSUFFICIENT_STOCK';
   ROLLBACK;
 ELSE
   UPDATE products SET stock=stock-p_quantity WHERE id=p_product_id;
   INSERT INTO orders(product_id,quantity,status) VALUES(p_product_id,p_quantity,'PLACED');
   SET p_order_id=LAST_INSERT_ID(); SET p_message='SUCCESS';
   COMMIT;
 END IF;
END//
DROP PROCEDURE IF EXISTS sp_transfer//
CREATE PROCEDURE sp_transfer(IN p_from BIGINT, IN p_to BIGINT, IN p_amount BIGINT)
BEGIN
 DECLARE from_balance BIGINT;
 START TRANSACTION;
 SELECT balance INTO from_balance FROM accounts WHERE id=p_from FOR UPDATE;
 IF from_balance IS NULL OR from_balance<p_amount OR p_amount<=0 THEN
   SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT='TRANSFER_REJECTED';
 END IF;
 UPDATE accounts SET balance=balance-p_amount WHERE id=p_from;
 UPDATE accounts SET balance=balance+p_amount WHERE id=p_to;
 COMMIT;
END//
DELIMITER ;
CREATE TABLE IF NOT EXISTS accounts(id BIGINT PRIMARY KEY, balance BIGINT NOT NULL);
INSERT INTO accounts VALUES(101,100000),(202,50000) ON DUPLICATE KEY UPDATE balance=VALUES(balance);
CREATE TABLE IF NOT EXISTS learners(id BIGINT PRIMARY KEY, name VARCHAR(100), progress INT NOT NULL);
CREATE OR REPLACE VIEW vw_learner_progress AS SELECT id, name, progress FROM learners;
INSERT INTO learners VALUES(1,'Asha',20),(2,'Ravi',45),(3,'Meena',80) ON DUPLICATE KEY UPDATE name=VALUES(name);
