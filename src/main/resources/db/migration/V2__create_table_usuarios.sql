CREATE TABLE usuarios (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          apellido VARCHAR(50) NOT NULL,
                          email VARCHAR(50) NOT NULL UNIQUE,
                          enabled BIT(1) NOT NULL,
                          nombre VARCHAR(50) NOT NULL,
                          password VARCHAR(50) NOT NULL,
                          role ENUM('ADMINISTRADOR', 'USUARIO', 'EXPECTADOR') NOT NULL,
                          username VARCHAR(50) NOT NULL UNIQUE
);