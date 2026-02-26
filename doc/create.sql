CREATE USER 'proy'@'localhost' IDENTIFIED BY 'password';

CREATE DATABASE carrito_db;

GRANT ALL PRIVILEGES ON carrito_db.* TO 'proy'@'localhost';

USE carrito_db;