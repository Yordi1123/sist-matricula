-- =========================================================
-- Datos de ejemplo: Sistema de Gestión de Matrículas
-- I.E. Experimental - Año lectivo 2026
-- Este script es idempotente: puede ejecutarse en cada arranque
-- sin duplicar filas (ON CONFLICT / NOT EXISTS).
-- Orden de inserción respeta las llaves foráneas:
-- apoderados -> estudiantes -> matriculas
-- =========================================================

-- ===== Apoderados =====
INSERT INTO apoderados (nombres, apellidos, dni, telefono, email)
VALUES
    ('Juan Carlos', 'Quispe Mamani', '45678912', '987654321', 'juan.quispe@gmail.com'),
    ('María Elena', 'Torres Huamán', '41234567', '956123478', 'maria.torres@gmail.com'),
    ('Pedro Pablo', 'Rodríguez Vargas', '42345678', '934567812', 'pedro.rodriguez@hotmail.com'),
    ('Rosa Isabel', 'Flores Condori', '43456789', '978123456', 'rosa.flores@gmail.com'),
    ('Luis Alberto', 'Sánchez Paredes', '44567891', '912345678', 'luis.sanchez@outlook.com')
ON CONFLICT (dni) DO NOTHING;

-- ===== Estudiantes =====
-- Familia Quispe (2 hermanos)
INSERT INTO estudiantes (nombres, apellidos, dni, fecha_nacimiento, nivel, grado, apoderado_id)
SELECT 'Fernando', 'Quispe Ríos', '78912345', DATE '2015-03-12', 'Primaria', '5°', a.id
FROM apoderados a WHERE a.dni = '45678912'
ON CONFLICT (dni) DO NOTHING;

INSERT INTO estudiantes (nombres, apellidos, dni, fecha_nacimiento, nivel, grado, apoderado_id)
SELECT 'Camila', 'Quispe Ríos', '78912346', DATE '2017-07-22', 'Primaria', '3°', a.id
FROM apoderados a WHERE a.dni = '45678912'
ON CONFLICT (dni) DO NOTHING;

-- Familia Torres (hija única)
INSERT INTO estudiantes (nombres, apellidos, dni, fecha_nacimiento, nivel, grado, apoderado_id)
SELECT 'Valentina', 'Torres Salazar', '79123456', DATE '2012-11-05', 'Secundaria', '3°', a.id
FROM apoderados a WHERE a.dni = '41234567'
ON CONFLICT (dni) DO NOTHING;

-- Familia Rodríguez (2 hermanos)
INSERT INTO estudiantes (nombres, apellidos, dni, fecha_nacimiento, nivel, grado, apoderado_id)
SELECT 'Diego', 'Rodríguez Castillo', '80123456', DATE '2010-01-15', 'Secundaria', '5°', a.id
FROM apoderados a WHERE a.dni = '42345678'
ON CONFLICT (dni) DO NOTHING;

INSERT INTO estudiantes (nombres, apellidos, dni, fecha_nacimiento, nivel, grado, apoderado_id)
SELECT 'Andrea', 'Rodríguez Castillo', '80123457', DATE '2013-09-30', 'Secundaria', '1°', a.id
FROM apoderados a WHERE a.dni = '42345678'
ON CONFLICT (dni) DO NOTHING;

-- Familia Flores (hija única)
INSERT INTO estudiantes (nombres, apellidos, dni, fecha_nacimiento, nivel, grado, apoderado_id)
SELECT 'Gabriela', 'Flores Yupanqui', '81234567', DATE '2016-05-18', 'Primaria', '4°', a.id
FROM apoderados a WHERE a.dni = '43456789'
ON CONFLICT (dni) DO NOTHING;

-- Familia Sánchez (2 hermanos)
INSERT INTO estudiantes (nombres, apellidos, dni, fecha_nacimiento, nivel, grado, apoderado_id)
SELECT 'Mateo', 'Sánchez Delgado', '82345678', DATE '2018-02-09', 'Primaria', '2°', a.id
FROM apoderados a WHERE a.dni = '44567891'
ON CONFLICT (dni) DO NOTHING;

INSERT INTO estudiantes (nombres, apellidos, dni, fecha_nacimiento, nivel, grado, apoderado_id)
SELECT 'Rodrigo', 'Sánchez Delgado', '82345679', DATE '2014-12-25', 'Secundaria', '2°', a.id
FROM apoderados a WHERE a.dni = '44567891'
ON CONFLICT (dni) DO NOTHING;

-- ===== Matrículas (año lectivo 2026) =====
INSERT INTO matriculas (estudiante_id, fecha_matricula, anio_lectivo, estado, monto_pagado, observaciones)
SELECT e.id, DATE '2026-02-15', 2026, 'PENDIENTE', 0.00, 'A la espera del pago de matrícula'
FROM estudiantes e
WHERE e.dni = '78912345'
AND NOT EXISTS (SELECT 1 FROM matriculas m WHERE m.estudiante_id = e.id AND m.anio_lectivo = 2026);

INSERT INTO matriculas (estudiante_id, fecha_matricula, anio_lectivo, estado, monto_pagado, observaciones)
SELECT e.id, DATE '2026-02-16', 2026, 'PAGADO', 350.00, 'Pago realizado por transferencia'
FROM estudiantes e
WHERE e.dni = '78912346'
AND NOT EXISTS (SELECT 1 FROM matriculas m WHERE m.estudiante_id = e.id AND m.anio_lectivo = 2026);

INSERT INTO matriculas (estudiante_id, fecha_matricula, anio_lectivo, estado, monto_pagado, observaciones)
SELECT e.id, DATE '2026-02-18', 2026, 'VALIDADO', 400.00, 'Documentación revisada y validada'
FROM estudiantes e
WHERE e.dni = '79123456'
AND NOT EXISTS (SELECT 1 FROM matriculas m WHERE m.estudiante_id = e.id AND m.anio_lectivo = 2026);

INSERT INTO matriculas (estudiante_id, fecha_matricula, anio_lectivo, estado, monto_pagado, observaciones)
SELECT e.id, DATE '2026-02-10', 2026, 'CONCLUIDO', 450.00, 'Proceso de matrícula finalizado'
FROM estudiantes e
WHERE e.dni = '80123456'
AND NOT EXISTS (SELECT 1 FROM matriculas m WHERE m.estudiante_id = e.id AND m.anio_lectivo = 2026);

INSERT INTO matriculas (estudiante_id, fecha_matricula, anio_lectivo, estado, monto_pagado, observaciones)
SELECT e.id, DATE '2026-02-20', 2026, 'PAGADO', 320.00, 'Pago realizado en efectivo'
FROM estudiantes e
WHERE e.dni = '81234567'
AND NOT EXISTS (SELECT 1 FROM matriculas m WHERE m.estudiante_id = e.id AND m.anio_lectivo = 2026);

INSERT INTO matriculas (estudiante_id, fecha_matricula, anio_lectivo, estado, monto_pagado, observaciones)
SELECT e.id, DATE '2026-02-21', 2026, 'PENDIENTE', 0.00, 'Falta entrega de certificado de estudios'
FROM estudiantes e
WHERE e.dni = '82345678'
AND NOT EXISTS (SELECT 1 FROM matriculas m WHERE m.estudiante_id = e.id AND m.anio_lectivo = 2026);
