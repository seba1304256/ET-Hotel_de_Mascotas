drop table estadias cascade constraints;
drop table duenios cascade constraints;

create table duenios(
    id number generated always as identity primary key,
    rut varchar2(12)  not null unique check(regexp_like(rut, '^[0-9]{1,2}\.[0-9]{3}\.[0-9]{3}-[0-9Kk]$')), -- es una expresion regular(regex) que obliga a que el texto cumpla exactamente con el formato (regexp_like comprueba si un texto cumple con un patron especifico)
    nombre_completo varchar2(70) not null,
    telefono varchar2(9) not null,
    correo varchar2(100) not null
);

create table estadias(
    id number generated always as identity primary key,
    codigo_estadia  varchar2(10) not null unique,
    tipo_estadia    varchar2(20) not null check(tipo_estadia in ('EstadiaEstandar','EstadiaVIP','EstadiaEspecial')),
    nombre_mascota  varchar2(30) not null,
    especie         varchar2(10) not null check(especie in('Perro','Gato')),
    noches          NUMBER(2)     NOT NULL CHECK (noches BETWEEN 1 AND 30),
    fecha_ingreso   DATE          NOT NULL,
    estado          VARCHAR2(20)  DEFAULT 'Registrada' NOT NULL CHECK (estado IN ('Registrada', 'Confirmada', 'En alojamiento', 'Finalizada')),
    -- Atributos propios EstadiaEstandar
    incluye_paseos  CHAR(1)       DEFAULT 'N' NOT NULL CHECK (incluye_paseos IN ('S', 'N')),
    cantidad_paseos_diarios           NUMBER(1)     DEFAULT 0 NOT NULL CHECK (cantidad_paseos_diarios BETWEEN 0 AND 3),
    -- Atributos propios EstadiaVIP 
    tipo_habitacion VARCHAR2(15)  CHECK (tipo_habitacion IN ('Individual', 'Suite')),
    alimentacion_premium              CHAR(1)       DEFAULT 'N' NOT NULL CHECK (alimentacion_premium IN ('S', 'N')),
    
    -- Atributos propios EstadiaEspecial
    requiere_medicacion               CHAR(1)       DEFAULT 'N' NOT NULL CHECK (requiere_medicacion IN ('S', 'N')),
    cantidad_administraciones_diarias NUMBER(1)     DEFAULT 0 NOT NULL CHECK (cantidad_administraciones_diarias BETWEEN 0 AND 4),
    
    -- Valor calculado polimórfico (CLP) y clave foránea
    costo_total                       NUMBER(10)    NOT NULL CHECK (costo_total >= 0),
    duenio_id                         NUMBER        NOT NULL REFERENCES duenios(id),

    -- Reglas de consistencia por tipo de estadía
    CONSTRAINT chk_estandar_paseos    CHECK (incluye_paseos = 'S' OR cantidad_paseos_diarios = 0),
    CONSTRAINT chk_especial_medicinas CHECK (requiere_medicacion = 'S' OR cantidad_administraciones_diarias = 0)

);
INSERT INTO duenios (rut, nombre_completo, telefono, correo) VALUES ('18.456.789-5', 'Camila Soto Valdes', '987654321', 'camila.soto@gmail.com');
INSERT INTO duenios (rut, nombre_completo, telefono, correo) VALUES ('15.234.567-8', 'Matias Rojas Munoz', '912345678', 'm.rojas@outlook.cl');
INSERT INTO duenios (rut, nombre_completo, telefono, correo) VALUES ('19.876.543-2', 'Valentina Perez Diaz', '956781234', 'vale.perez@gmail.com');
INSERT INTO duenios (rut, nombre_completo, telefono, correo) VALUES ('12.345.678-5', 'Carlos Mendoza Silva', '934567890', 'cmendoza@correo.cl');

-- insertando datos de pruebas.
INSERT INTO estadias (codigo_estadia, tipo_estadia, nombre_mascota, especie, noches, fecha_ingreso, estado, incluye_paseos, cantidad_paseos_diarios, tipo_habitacion, alimentacion_premium, requiere_medicacion, cantidad_administraciones_diarias, costo_total, duenio_id)
VALUES ('EST-001', 'EstadiaEstandar', 'Max', 'Perro', 3, TO_DATE('2026-12-15', 'YYYY-MM-DD'), 'Registrada', 'S', 2, NULL, 'N', 'N', 0, 66000, 1);

INSERT INTO estadias (codigo_estadia, tipo_estadia, nombre_mascota, especie, noches, fecha_ingreso, estado, incluye_paseos, cantidad_paseos_diarios, tipo_habitacion, alimentacion_premium, requiere_medicacion, cantidad_administraciones_diarias, costo_total, duenio_id)
VALUES ('EST-002', 'EstadiaEstandar', 'Michi', 'Gato', 4, TO_DATE('2026-12-16', 'YYYY-MM-DD'), 'Confirmada', 'N', 0, NULL, 'N', 'N', 0, 72000, 2);

INSERT INTO estadias (codigo_estadia, tipo_estadia, nombre_mascota, especie, noches, fecha_ingreso, estado, incluye_paseos, cantidad_paseos_diarios, tipo_habitacion, alimentacion_premium, requiere_medicacion, cantidad_administraciones_diarias, costo_total, duenio_id)
VALUES ('EST-003', 'EstadiaVIP', 'Thor', 'Perro', 5, TO_DATE('2026-12-14', 'YYYY-MM-DD'), 'En alojamiento', 'N', 0, 'Suite', 'S', 'N', 0, 235000, 1);

INSERT INTO estadias (codigo_estadia, tipo_estadia, nombre_mascota, especie, noches, fecha_ingreso, estado, incluye_paseos, cantidad_paseos_diarios, tipo_habitacion, alimentacion_premium, requiere_medicacion, cantidad_administraciones_diarias, costo_total, duenio_id)
VALUES ('EST-004', 'EstadiaVIP', 'Luna', 'Gato', 2, TO_DATE('2026-12-18', 'YYYY-MM-DD'), 'Registrada', 'N', 0, 'Individual', 'N', 'N', 0, 60000, 3);

INSERT INTO estadias (codigo_estadia, tipo_estadia, nombre_mascota, especie, noches, fecha_ingreso, estado, incluye_paseos, cantidad_paseos_diarios, tipo_habitacion, alimentacion_premium, requiere_medicacion, cantidad_administraciones_diarias, costo_total, duenio_id)
VALUES ('EST-005', 'EstadiaEspecial', 'Rocky', 'Perro', 6, TO_DATE('2026-12-13', 'YYYY-MM-DD'), 'En alojamiento', 'N', 0, NULL, 'N', 'S', 2, 192000, 4);

INSERT INTO estadias (codigo_estadia, tipo_estadia, nombre_mascota, especie, noches, fecha_ingreso, estado, incluye_paseos, cantidad_paseos_diarios, tipo_habitacion, alimentacion_premium, requiere_medicacion, cantidad_administraciones_diarias, costo_total, duenio_id)
VALUES ('EST-006', 'EstadiaEspecial', 'Nala', 'Gato', 3, TO_DATE('2026-12-10', 'YYYY-MM-DD'), 'Finalizada', 'N', 0, NULL, 'N', 'N', 0, 75000, 2);

COMMIT;


