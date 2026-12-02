SELECT t.id, m.nombre, t.medicamento, t.dosis, t.frecuencia
FROM tratamientos t
INNER JOIN mascotas m ON m.id = t.mascota_id
ORDER BY t.id DESC;

SELECT r.id, m.nombre, r.tipo, r.fecha, r.detalle, r.proxima_fecha
FROM registros_salud r
INNER JOIN mascotas m ON m.id = r.mascota_id
WHERE r.mascota_id = 1;

SELECT COUNT(*) FROM tratamientos WHERE mascota_id = 1;

SELECT texto FROM consejos WHERE especie = 'Perro' OR especie = 'General';

SELECT * FROM usuarios WHERE correo = 'demo@petsalud.com' AND clave = '123456';