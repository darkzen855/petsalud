CREATE TABLE mascotas (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL,
    especie TEXT NOT NULL,
    raza TEXT NOT NULL,
    sexo TEXT NOT NULL,
    edad TEXT NOT NULL,
    peso REAL NOT NULL
);

CREATE TABLE tratamientos (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    mascota_id INTEGER NOT NULL,
    medicamento TEXT NOT NULL,
    dosis TEXT NOT NULL,
    frecuencia TEXT NOT NULL,
    recordatorio INTEGER NOT NULL,
    con_alimento INTEGER NOT NULL,
    FOREIGN KEY (mascota_id) REFERENCES mascotas(id)
);

CREATE TABLE usuarios (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL,
    correo TEXT NOT NULL UNIQUE,
    clave TEXT NOT NULL
);

CREATE TABLE registros_salud (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    mascota_id INTEGER NOT NULL,
    tipo TEXT NOT NULL,
    fecha TEXT NOT NULL,
    detalle TEXT NOT NULL,
    proxima_fecha TEXT NOT NULL,
    FOREIGN KEY (mascota_id) REFERENCES mascotas(id)
);

CREATE TABLE consejos (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    especie TEXT NOT NULL,
    texto TEXT NOT NULL
);