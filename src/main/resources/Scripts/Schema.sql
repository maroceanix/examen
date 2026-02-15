-- Creación de la base de datos
CREATE DATABASE IF NOT EXISTS lazaro_shipping_db;
USE lazaro_shipping_db;

-- Tabla Base: Buque
CREATE TABLE Buque (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    codigoIMO VARCHAR(20) NOT NULL UNIQUE,
    nombre VARCHAR(100) NOT NULL,
    caladoMaximo DOUBLE CHECK (caladoMaximo BETWEEN 5 AND 40)
);

-- Tabla Especializada: Portacontenedores (Herencia JOINED)
CREATE TABLE Portacontenedor (
    id BIGINT PRIMARY KEY,
    maxTEUs INT NOT NULL,
    tipoGrua VARCHAR(50),
    FOREIGN KEY (id) REFERENCES Buque(id) ON DELETE CASCADE
);

-- Tabla Especializada: BuqueCisterna (Herencia JOINED)
CREATE TABLE BuqueCisterna (
    id BIGINT PRIMARY KEY,
    capacidadM3 DOUBLE NOT NULL,
    tipoDobleCasco VARCHAR(50),
    FOREIGN KEY (id) REFERENCES Buque(id) ON DELETE CASCADE
);

-- Tabla Capitanes
CREATE TABLE Capitan (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    registroMaritimo VARCHAR(50) UNIQUE NOT NULL,
    millasNavegadas INT DEFAULT 0
);

-- Tabla Intervenciones (Relación ManyToOne con Buque)
CREATE TABLE IntervencionAstillero (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    fechaEntrada DATE NOT NULL,
    motivo VARCHAR(255),
    coste DOUBLE,
    buque_id BIGINT,
    FOREIGN KEY (buque_id) REFERENCES Buque(id)
);

-- Tabla de relación Muchos a Muchos (Certificaciones)
CREATE TABLE capitan_buque (
    capitan_id BIGINT,
    buque_id BIGINT,
    PRIMARY KEY (capitan_id, buque_id),
    FOREIGN KEY (capitan_id) REFERENCES Capitan(id),
    FOREIGN KEY (buque_id) REFERENCES Buque(id)
);