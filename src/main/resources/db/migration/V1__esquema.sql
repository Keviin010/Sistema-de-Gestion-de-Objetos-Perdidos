CREATE TABLE categorias (
    id     BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE ubicaciones (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre     VARCHAR(100) NOT NULL UNIQUE,
    tipo_lugar VARCHAR(50)  NOT NULL
);

CREATE TABLE personas (
    id       BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre   VARCHAR(150) NOT NULL,
    telefono VARCHAR(30)  NOT NULL,
    email    VARCHAR(150) NOT NULL UNIQUE,
    tipo     VARCHAR(30)  NOT NULL,
    CONSTRAINT chk_persona_tipo CHECK (tipo IN ('REPORTA_ENCONTRADO', 'RECLAMA'))
);

CREATE TABLE objetos (
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,
    descripcion      VARCHAR(255) NOT NULL,
    categoria_id     BIGINT       NOT NULL,
    ubicacion_id     BIGINT       NOT NULL,
    fecha_encontrado DATE         NOT NULL,
    estado           VARCHAR(20)  NOT NULL,
    version          BIGINT       NOT NULL DEFAULT 0,
    CONSTRAINT fk_objeto_categoria FOREIGN KEY (categoria_id) REFERENCES categorias (id),
    CONSTRAINT fk_objeto_ubicacion FOREIGN KEY (ubicacion_id) REFERENCES ubicaciones (id),
    CONSTRAINT chk_objeto_estado CHECK (estado IN ('ENCONTRADO', 'EN_CUSTODIA', 'RECLAMADO'))
);

CREATE TABLE reclamos (
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,
    objeto_id        BIGINT      NOT NULL,
    persona_id       BIGINT      NOT NULL,
    fecha_reclamo    DATE        NOT NULL,
    estado           VARCHAR(20) NOT NULL,
    fecha_resolucion DATE,
    CONSTRAINT fk_reclamo_objeto FOREIGN KEY (objeto_id) REFERENCES objetos (id),
    CONSTRAINT fk_reclamo_persona FOREIGN KEY (persona_id) REFERENCES personas (id),
    CONSTRAINT chk_reclamo_estado CHECK (estado IN ('PENDIENTE', 'VERIFICADO', 'RECHAZADO'))
);
