--Creacion de la base de datos
CREATE DATABASE SistemaPortuarioPOO;

USE SistemaPortuarioPOO;

CREATE TABLE Puerto(
    codigo NVARCHAR(20) PRIMARY KEY,
    pais NVARCHAR (150) NOT NULL,
    cantidadBarcos INT CHECK(cantidadBarcos>=0) NOT NULL,
    ciudad NVARCHAR(150) NOT NULL,
    nombre NVARCHAR(150) NOT NULL
);

CREATE TABLE Usuario(
    idUsuario NVARCHAR(20) PRIMARY KEY,
    usuario NVARCHAR(150) NOT NULL,
    contrasena NVARCHAR(255) NOT NULL,
    tipoUsuario NVARCHAR(50) NOT NULL
);

CREATE TABLE Barco(
    matricula NVARCHAR(20) PRIMARY KEY,
    bandera NVARCHAR(150) NOT NULL,
    nombre NVARCHAR(150) NOT NULL,
    peso DECIMAL(10,2) CHECK(peso>0) NOT NULL,
    botadura DATE NOT NULL
);

CREATE TABLE Atraco(
    idAtraco INT IDENTITY(1,1) PRIMARY KEY,
    fecha DATE DEFAULT GETDATE(),
    matricula_FK NVARCHAR(20) FOREIGN KEY REFERENCES Barco(matricula),
    codigo_FK NVARCHAR(20) FOREIGN KEY REFERENCES Puerto(codigo)
);

CREATE TABLE Transaccion(
    claveTransaccion NVARCHAR(20) PRIMARY KEY,
    tipoTransaccion NVARCHAR(150) NOT NULL,
    fechaTransaccion DATETIME DEFAULT GETDATE(),
    cantidadElementosCarga DECIMAL(6,2) CHECK(cantidadElementosCarga>=0) NOT NULL,
    cantidadElementosDescarga DECIMAL(6,2) CHECK(cantidadElementosDescarga>=0) NOT NULL,
    idAtraco_FK INT FOREIGN KEY REFERENCES Atraco(idAtraco)

);

CREATE TABLE BarcoPasajero(
    matricula NVARCHAR(20) PRIMARY KEY,
    cantidadPasajeros INT CHECK(cantidadPasajeros>=0) NULL,
    numeroPisos INT CHECK(numeroPisos > 0) NOT NULL,
    tipoViaje NVARCHAR(150) NOT NULL,
    FOREIGN KEY (matricula) REFERENCES Barco(matricula)
);

CREATE TABLE BarcoCarga(
    matricula NVARCHAR(20) PRIMARY KEY,
    cantidadContenedores INT CHECK(cantidadContenedores>0) NOT NULL,
    FOREIGN KEY (matricula) REFERENCES Barco(matricula)
);

CREATE TABLE BarcoPesca(
    matricula NVARCHAR(20) PRIMARY KEY,
    cantidadToneladas DECIMAL(6,2) CHECK(cantidadToneladas>0) NULL,
    FOREIGN KEY (matricula) REFERENCES Barco(matricula)
);

CREATE TABLE ZonaPesquera(
    claveGeolocalizacion NVARCHAR(20) PRIMARY KEY,
    latitud DECIMAL(10,2) CHECK(latitud>-90 AND latitud<90) NOT NULL,
    longitud DECIMAL(10,2) CHECK(longitud>-180 AND longitud<180) NOT NULL,
    radioKm DECIMAL(10,2) CHECK(radioKm>0) NOT NULL
);

CREATE TABLE BarcoZona(
    idNavegacion INT IDENTITY(1,1) PRIMARY KEY,
    salida DATETIME DEFAULT GETDATE(),
    entrada DATETIME DEFAULT GETDATE(),
    matricula_FK NVARCHAR(20) FOREIGN KEY REFERENCES BarcoPesca(matricula),
    claveGeolocalizacion_FK NVARCHAR(20) FOREIGN KEY REFERENCES ZonaPesquera(claveGeolocalizacion)

);

CREATE TABLE TipoPescado(
    idTipo INT IDENTITY(1,1) PRIMARY KEY,
    nombre NVARCHAR(150) NOT NULL,
    matricula_FK NVARCHAR(20) FOREIGN KEY REFERENCES BarcoPesca(matricula)
);

CREATE TABLE EspeciesPeces(
    idEspecie INT IDENTITY(1,1) PRIMARY KEY,
    especie NVARCHAR(150) NOT NULL,
    claveGeolocalizacion_FK NVARCHAR(20) FOREIGN KEY REFERENCES ZonaPesquera(claveGeolocalizacion)
);