CREATE TABLE carrito_db.usuario (
             id int NOT NULL AUTO_INCREMENT,
             username varchar(60) DEFAULT NULL,
             password varchar(20) DEFAULT NULL,
             rol int default 0,
             PRIMARY KEY (id)
);

CREATE TABLE carrito_db.torneo (
             id int NOT NULL AUTO_INCREMENT,
             nombre varchar(60) DEFAULT NULL,
             descripcion varchar(20) DEFAULT NULL,
             estado int default 0,
             PRIMARY KEY (id)
);