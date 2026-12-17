
DROP DATABASE IF EXISTS motorsur;
CREATE DATABASE motorsur CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE motorsur;

CREATE TABLE tipo_vehiculo (
	id_tipo INT NOT NULL,
	descripcion VARCHAR(40) NOT NULL,
	CONSTRAINT pk_tipo_vehiculo PRIMARY KEY (id_tipo),
	CONSTRAINT un_tipo_vehiculo_descripcion UNIQUE (descripcion)
);

CREATE TABLE estado_vehiculo (
	id_estado INT NOT NULL,
	descripcion VARCHAR(40) NOT NULL,
	CONSTRAINT pk_estado_vehiculo PRIMARY KEY (id_estado),
	CONSTRAINT un_estado_vehiculo_descripcion UNIQUE (descripcion)
);
	
CREATE TABLE propietario (
	rut VARCHAR(12) NOT NULL,
	nombre_completo VARCHAR(100) NOT NULL,
	telefono VARCHAR(9) NOT NULL,
	CONSTRAINT pk_propietario PRIMARY KEY (rut)
);

CREATE TABLE vehiculo (
	patente VARCHAR(6) NOT NULL,
	id_tipo INT NOT NULL,
	id_estado INT NOT NULL,
	rut VARCHAR(12) NOT NULL,
	marca VARCHAR(50) NOT NULL,
	modelo VARCHAR(50) NOT NULL,
	anio_fabricacion INT NOT NULL,
	kilometraje INT NOT NULL,
	cantidad_puertas INT NULL,
	combustible VARCHAR(20) NULL,
	cilindrada INT NULL,
	tipo_uso VARCHAR(20) NULL,
	capacidad_carga DECIMAL(5,2) NULL,
	cantidad_ejes INT NULL,
	CONSTRAINT pk_vehiculo PRIMARY KEY (patente),
	CONSTRAINT fk_tipo_vehiculo FOREIGN KEY (id_tipo) REFERENCES tipo_vehiculo (id_tipo),
	CONSTRAINT fk_estado_vehiculo FOREIGN KEY (id_estado) REFERENCES estado_vehiculo (id_estado),
	CONSTRAINT fk_propietario_vehiculo FOREIGN KEY (rut) REFERENCES propietario (rut),
	CONSTRAINT ck_vehiculo_anio_fabricacion CHECK ( anio_fabricacion BETWEEN 1980 AND 2026),
	CONSTRAINT ck_vehiculo_kilometraje CHECK ( kilometraje >= 0),
	CONSTRAINT ck_vehiculo_cantidad_puertas CHECK ( cantidad_puertas BETWEEN 2 AND 5),
	CONSTRAINT ck_vehiculo_cilindrada CHECK ( cilindrada BETWEEN 50 AND 2000),
	CONSTRAINT ck_vehiculo_capacidad_carga CHECK ( capacidad_carga > 0 AND capacidad_carga <= 45),
	CONSTRAINT ck_vehiculo_cantidad_ejes CHECK ( cantidad_ejes BETWEEN 2 AND 9)
	);
	
INSERT INTO tipo_vehiculo (id_tipo, descripcion) VALUES (1, 'Auto');
INSERT INTO tipo_vehiculo (id_tipo, descripcion) VALUES (2, 'Motocicleta');
INSERT INTO tipo_vehiculo (id_tipo, descripcion) VALUES (3, 'Camión');
INSERT INTO estado_vehiculo (id_estado, descripcion) VALUES (1, 'Recibido');
INSERT INTO estado_vehiculo (id_estado, descripcion) VALUES (2, 'En reparación');
INSERT INTO estado_vehiculo (id_estado, descripcion) VALUES (3, 'Listo');
INSERT INTO estado_vehiculo (id_estado, descripcion) VALUES (4, 'Entregado');

