-- =====================================================
-- Script para crear usuarios de prueba adicionales
-- Ejecutar en MySQL Workbench DESPUÉS de los scripts 01 y 02
-- =====================================================

USE serfinsa;

-- =====================================================
-- CREAR USUARIOS DE PRUEBA ADICIONALES
-- =====================================================

-- Usuario con rol USER (contraseña: user123)
INSERT IGNORE INTO users (first_name, last_name, email, password, enabled) VALUES
('Juan', 'Pérez', 'juan.perez@serfinsa.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', TRUE);

-- Usuario con rol USER (contraseña: password)
INSERT IGNORE INTO users (first_name, last_name, email, password, enabled) VALUES
('María', 'González', 'maria.gonzalez@serfinsa.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', TRUE);

-- Usuario deshabilitado para pruebas (contraseña: disabled123)
INSERT IGNORE INTO users (first_name, last_name, email, password, enabled) VALUES
('Carlos', 'Deshabilitado', 'carlos.disabled@serfinsa.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', FALSE);

-- =====================================================
-- ASIGNAR ROLES A LOS USUARIOS
-- =====================================================

-- Asignar rol USER a Juan Pérez
INSERT IGNORE INTO user_roles (user_id, role_id) 
SELECT u.id, r.id 
FROM users u, roles r 
WHERE u.email = 'juan.perez@serfinsa.com' AND r.name = 'USER';

-- Asignar rol USER a María González
INSERT IGNORE INTO user_roles (user_id, role_id) 
SELECT u.id, r.id 
FROM users u, roles r 
WHERE u.email = 'maria.gonzalez@serfinsa.com' AND r.name = 'USER';

-- Asignar rol USER a Carlos (aunque esté deshabilitado)
INSERT IGNORE INTO user_roles (user_id, role_id) 
SELECT u.id, r.id 
FROM users u, roles r 
WHERE u.email = 'carlos.disabled@serfinsa.com' AND r.name = 'USER';

-- =====================================================
-- CREAR PRODUCTOS ADICIONALES PARA PRUEBAS
-- =====================================================

-- Productos creados por Juan Pérez
INSERT IGNORE INTO products (name, description, price, stock, product_type_id, created_by) VALUES
('Tablet iPad Pro', 'Tablet profesional para diseño y productividad', 999.00, 15, 1, 
 (SELECT id FROM users WHERE email = 'juan.perez@serfinsa.com')),
('Jeans Denim Clásico', 'Pantalón de mezclilla azul, talla 32', 45.00, 80, 2, 
 (SELECT id FROM users WHERE email = 'juan.perez@serfinsa.com'));

-- Productos creados por María González
INSERT IGNORE INTO products (name, description, price, stock, product_type_id, created_by) VALUES
('Té Verde Orgánico', 'Té verde premium, 100 bolsitas', 12.00, 300, 3, 
 (SELECT id FROM users WHERE email = 'maria.gonzalez@serfinsa.com')),
('Mesa de Centro Moderna', 'Mesa de centro de vidrio templado', 180.00, 12, 4, 
 (SELECT id FROM users WHERE email = 'maria.gonzalez@serfinsa.com'));

-- =====================================================
-- VERIFICAR USUARIOS CREADOS
-- =====================================================
SELECT 'USUARIOS DE PRUEBA CREADOS:' as info;
SELECT 
    u.id,
    u.first_name,
    u.last_name,
    u.email,
    u.enabled,
    GROUP_CONCAT(r.name) as roles
FROM users u
LEFT JOIN user_roles ur ON u.id = ur.user_id
LEFT JOIN roles r ON ur.role_id = r.id
GROUP BY u.id, u.first_name, u.last_name, u.email, u.enabled
ORDER BY u.id;

-- =====================================================
-- CREDENCIALES DE PRUEBA
-- =====================================================
SELECT 'CREDENCIALES DE PRUEBA:' as info;
SELECT 
    'admin@serfinsa.com' as email, 
    'admin123' as password, 
    'ADMIN' as role, 
    'Acceso total' as description
UNION ALL
SELECT 
    'juan.perez@serfinsa.com' as email, 
    'password' as password, 
    'USER' as role, 
    'Acceso limitado' as description
UNION ALL
SELECT 
    'maria.gonzalez@serfinsa.com' as email, 
    'password' as password, 
    'USER' as role, 
    'Acceso limitado' as description
UNION ALL
SELECT 
    'carlos.disabled@serfinsa.com' as email, 
    'password' as password, 
    'USER' as role, 
    'Usuario deshabilitado' as description;
