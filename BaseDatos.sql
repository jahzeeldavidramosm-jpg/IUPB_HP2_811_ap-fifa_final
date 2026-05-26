-- ============================================================
-- SCRIPT DE CREACIÓN DE BASE DE DATOS - API Monedas
-- Motor: PostgreSQL
-- Ejecutar en pgAdmin: Query Tool
-- ============================================================

-- 1. Primero crea la base de datos desde pgAdmin
--    (clic derecho en "Databases" → Create → Database)
--    Nombre: apimonedas
--    Luego abre el Query Tool sobre esa BD y ejecuta lo de abajo:

-- ============================================================
-- TABLA: moneda
-- ============================================================
CREATE TABLE IF NOT EXISTS moneda (
    "Id"      SERIAL PRIMARY KEY,
    "Moneda"  VARCHAR(100),
    "Sigla"   VARCHAR(5),
    "Simbolo" VARCHAR(5),
    "Emisor"  VARCHAR(100),
    "Imagen"  BYTEA
);

-- ============================================================
-- TABLA: cambiomoneda
-- ============================================================
CREATE TABLE IF NOT EXISTS cambiomoneda (
    "Id"       SERIAL PRIMARY KEY,
    "IdMoneda" INT NOT NULL,
    "Fecha"    TIMESTAMP,
    "Cambio"   FLOAT,
    CONSTRAINT fk_cambio_moneda FOREIGN KEY ("IdMoneda") REFERENCES moneda("Id")
);

-- Índice del taller
CREATE INDEX IF NOT EXISTS ixCambioMoneda ON cambiomoneda("IdMoneda");

-- ============================================================
-- TABLA: pais
-- ============================================================
CREATE TABLE IF NOT EXISTS pais (
    "Id"          SERIAL PRIMARY KEY,
    "Pais"        VARCHAR(50),
    "CodigoAlfa2" VARCHAR(5),
    "CodigoAlfa3" VARCHAR(5),
    "IdMoneda"    INT,
    "Mapa"        BYTEA,
    "Bandera"     BYTEA,
    CONSTRAINT fk_pais_moneda FOREIGN KEY ("IdMoneda") REFERENCES moneda("Id")
);

-- Índices del taller
CREATE INDEX IF NOT EXISTS ixPais ON pais("Pais");

-- ============================================================
-- DATOS DE PRUEBA (opcional, para probar la API desde Postman)
-- ============================================================
INSERT INTO moneda ("Moneda", "Sigla", "Simbolo", "Emisor")
VALUES
    ('Peso colombiano',   'COP', '$',  'Banco de la República'),
    ('Dólar americano',   'USD', '$',  'Federal Reserve'),
    ('Euro',              'EUR', '€',  'Banco Central Europeo'),
    ('Peso mexicano',     'MXN', '$',  'Banco de México');

INSERT INTO pais ("Pais", "CodigoAlfa2", "CodigoAlfa3", "IdMoneda")
VALUES
    ('Colombia',       'CO',  'COL', 1),
    ('Estados Unidos', 'US',  'USA', 2),
    ('Alemania',       'DE',  'DEU', 3),
    ('México',         'MX',  'MEX', 4);

INSERT INTO cambiomoneda ("IdMoneda", "Fecha", "Cambio")
VALUES
    (1, '2024-01-01 00:00:00', 3926.83),
    (1, '2024-02-01 00:00:00', 3980.50),
    (1, '2024-03-01 00:00:00', 4010.25),
    (2, '2024-01-01 00:00:00', 1.0),
    (3, '2024-01-01 00:00:00', 1.08);
