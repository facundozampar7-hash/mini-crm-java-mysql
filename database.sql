CREATE DATABASE mini_crm;
USE mini_crm;

CREATE TABLE clientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    monto DOUBLE NOT NULL
);