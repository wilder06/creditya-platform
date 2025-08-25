-- ==========================================
-- DATOS INICIALES (SEED DATA)
-- ==========================================
-- Roles base
INSERT INTO role (name, description) VALUES
                                         ('ADMIN', 'Administrador del sistema con acceso total'),
                                         ('USER', 'Usuario estándar con permisos limitados'),
                                         ('MANAGER', 'Usuario con permisos de gestión intermedia');

-- Usuarios de prueba
INSERT INTO "user" (name, last_name, birth_date, address, phone_number, email, base_salary, id_role)
VALUES
    ('Juan', 'Pérez', '1990-05-12', 'Av. Principal 123, Lima', '+51987654321', 'juan.perez@example.com', 3500.00, 1),
    ('María', 'Gómez', '1985-09-30', 'Calle Secundaria 456, Trujillo', '+51912345678', 'maria.gomez@example.com', 2800.50, 2),
    ('Carlos', 'Ramírez', '1992-11-21', 'Jr. Comercio 789, Arequipa', '+51955544433', 'carlos.ramirez@example.com', 4200.75, 3);