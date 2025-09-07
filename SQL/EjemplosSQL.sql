/*
Ejercicios prácticos de SQL
Operaciones básicas de SQL

Autor: Gabriela López Diego
Fecha: 05/09/2025
*/


-- Crear una base de datos llamada "Tienda"
CREATE DATABASE tienda;
USE tienda;

-- Crear una tabla llamada "Productos"
CREATE TABLE Productos(
    ID INT PRIMARY KEY AUTO_INCREMENT,
    Nombre VARCHAR(30) NOT NULL, 
    Precio FLOAT NOT NULL,
    Cantidad INT NOT NULL
);


-- Creamos otra tabla llamada "Clientes"
CREATE TABLE Clientes(
    ID INT PRIMARY KEY AUTO_INCREMENT,
    NOMBRE VARCHAR(20) NOT NULL,
    EMAIL VARCHAR(10) NOT NULL UNIQUE
);


-- Cramos una tabla llamada "Pedidos"
CREATE TABLE Pedidos(
    ID INT PRIMARY KEY AUTO_INCREMENT,
    ID_Cliente INT,
    ID_Producto INT,
    Fecha DATE NOT NULL,
    FOREIGN KEY (ID_Cliente) REFERENCES Clientes(ID),
    FOREIGN KEY (ID_Producto) REFERENCES Productos(ID)
);


-- INSERTAMOS DATOS EN LA TABLA PRODUCTOS 
INSERT INTO Productos (Nombre, Precio, Cantidad) VALUES ("Camisa", 250.00, 3);
INSERT INTO Productos (Nombre, Precio, Cantidad) VALUES ("Pantalón", 500.00, 2);
INSERT INTO Productos (Nombre, Precio, Cantidad) VALUES ("Zapatos", 750.00, 5);


-- INSERTAMOS DATOS EN LA TABLA CLIENTES 
INSERT INTO Clientes (Nombre, Email) VALUES ("Ana", "ana@gmail.com");
INSERT INTO Clientes (Nombre, Email) VALUES ("Luis", "luis@gmail.com");


-- INSERTAMOS DATOS EN LA TABLA PEDIDOS
INSERT INTO Pedidos (ID_Cliente, ID_Producto, Fecha) VALUES (1, 2, "2023-09-01");
INSERT INTO Pedidos (ID_Cliente, ID_Producto, Fecha) VALUES (2, 2, "2023-09-02");


-- CONSULTAS BÁSICAS
select * from productos;
select * from clientes;
select * from pedidos;

-- Consultar productos con precio mayor a 300
Select * from productos where precio > 300;

-- Consultar clientes con nombre "Ana"
Select * from clientes where nombre = "Ana";

-- Consultar pedidos realizados por el cliente con ID 1
Select * from pedidos where ID_Cliente = 1;

-- Actualizar el precio de un producto
UPDATE productos set precio = 600 where nombre = "Pantalón";
-- update tabla set columna = valorNuevo where condicion;


-- Eliminar un cliente 
Delete from clientes where nombre = "Ana";
-- SINTAXIS: DELETE FROM NOMBRE_TABLA WHERE CONDICION;


-- La siguiente consulta elimina duplicados y muestra las ciudades que no empiezan por vocales
select distinct city from station
where left(city ,1) not in ('a','e', 'i','o', 'u');


select * from CITY where COUNTRYCODE = 'USA' and POPULATION > 100000;


-- Muestra los nombres de los estudiantes con calificaciones superiores a 75 
-- y ordenados por los últimos tres caracteres de su nombre en orden ascendente.
select name from students
where marks > 75
ORDER BY RIGHT(Name, 3) asc, ID asc;

