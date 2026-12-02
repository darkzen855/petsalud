INSERT INTO usuarios (nombre, correo, clave) VALUES
('Victor', 'demo@petsalud.com', '123456');

INSERT INTO mascotas (nombre, especie, raza, sexo, edad, peso) VALUES
('Rocky', 'Perro', 'Labrador', 'Macho', '3 años', 28.5),
('Luna', 'Gato', 'Siamés', 'Hembra', '2 años', 4.2),
('Kiwi', 'Ave', 'Periquito', 'Macho', '1 año', 0.1);

INSERT INTO tratamientos (mascota_id, medicamento, dosis, frecuencia, recordatorio, con_alimento) VALUES
(1, 'Amoxicilina', '1 tableta', 'Cada 8 horas', 1, 1),
(1, 'Meloxicam', '0.5 ml', 'Cada 24 horas', 0, 1),
(2, 'Drontal', '1 tableta', 'Cada 12 horas', 1, 0);

INSERT INTO registros_salud (mascota_id, tipo, fecha, detalle, proxima_fecha) VALUES
(1, 'Vacuna', '15/10/2026', 'Vacuna antirrábica', '15/10/2027'),
(1, 'Control de salud', '20/11/2026', 'Peso normal, buen estado', '20/12/2026'),
(2, 'Visita veterinaria', '05/11/2026', 'Revisión de oídos', ''),
(3, 'Alimentación', '25/11/2026', 'Cambio a semillas sin girasol', '');

INSERT INTO consejos (especie, texto) VALUES
('Perro', 'Sácalo a pasear al menos 30 minutos al día.'),
('Perro', 'Desparasítalo cada 3 meses.'),
('Perro', 'Nunca le des chocolate, uvas ni cebolla.'),
('Gato', 'Limpia su arenero todos los días.'),
('Gato', 'Cepilla su pelo una vez por semana.'),
('Gato', 'Ten siempre agua fresca a su alcance.'),
('Ave', 'Cambia el agua y la comida de la jaula a diario.'),
('Ave', 'Evita corrientes de aire y humo cerca de la jaula.'),
('Conejo', 'Dale heno ilimitado para cuidar sus dientes.'),
('Conejo', 'No lo cargues de las orejas.'),
('General', 'Lleva a tu mascota al veterinario una vez al año.'),
('General', 'Mantén al día su carné de vacunas.'),
('General', 'Dale una dieta adecuada a su especie y edad.');