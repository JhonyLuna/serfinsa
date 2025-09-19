-- =====================================================
-- Script para insertar datos iniciales en SERFINSA
-- Ejecutar en MySQL Workbench DESPUÉS del script 01
-- =====================================================

USE serfinsa;

-- =====================================================
-- INSERTAR ROLES
-- =====================================================
INSERT IGNORE INTO roles (id, name, description) VALUES
(1, 'ADMIN', 'Administrador con acceso total al sistema'),
(2, 'USER', 'Usuario normal con acceso limitado');

-- =====================================================
-- INSERTAR USUARIO ADMINISTRADOR
-- =====================================================
-- Contraseña: admin123 (hash BCrypt)
INSERT IGNORE INTO users (id, first_name, last_name, email, password, enabled) VALUES
(1, 'Admin', 'Serfinsa', 'admin@serfinsa.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', TRUE);

-- =====================================================
-- ASIGNAR ROL DE ADMINISTRADOR
-- =====================================================
INSERT IGNORE INTO user_roles (user_id, role_id) VALUES
(1, 1);

-- =====================================================
-- INSERTAR TIPOS DE PRODUCTO
-- =====================================================
INSERT IGNORE INTO product_types (id, name, description) VALUES
(1, 'Electrónica', 'Dispositivos electrónicos y gadgets tecnológicos'),
(2, 'Ropa', 'Prendas de vestir y accesorios de moda'),
(3, 'Alimentos', 'Productos comestibles y bebidas'),
(4, 'Hogar', 'Artículos para el hogar y decoración'),
(5, 'Deportes', 'Equipos y accesorios deportivos');

-- =====================================================
-- INSERTAR PRODUCTOS DE EJEMPLO
-- =====================================================
INSERT IGNORE INTO products (id, name, description, price, stock, product_type_id, created_by) VALUES
(1, 'Laptop Gamer ASUS', 'Potente laptop para juegos de última generación con RTX 4060', 1200.00, 10, 1, 1),
(2, 'Camiseta Algodón Premium', 'Camiseta de algodón orgánico, talla M, color azul', 25.00, 150, 2, 1),
(3, 'Café Premium Arábica', 'Grano de café arábica 100% colombiano, 500g', 15.50, 200, 3, 1),
(4, 'Smartphone Samsung Galaxy', 'Teléfono inteligente con cámara de 108MP y 5G', 800.00, 25, 1, 1),
(5, 'Zapatillas Nike Air Max', 'Zapatillas deportivas para running, talla 42', 120.00, 50, 5, 1),
(6, 'Sofá 3 Plazas Moderno', 'Sofá cómodo para sala, color gris, tela resistente', 450.00, 8, 4, 1);

-- =====================================================
-- VERIFICAR DATOS INSERTADOS
-- =====================================================
SELECT 'Datos iniciales insertados exitosamente' as resultado;

-- Mostrar resumen de datos
SELECT 'RESUMEN DE DATOS INSERTADOS:' as info;
SELECT COUNT(*) as total_roles FROM roles;
SELECT COUNT(*) as total_users FROM users;
SELECT COUNT(*) as total_product_types FROM product_types;
SELECT COUNT(*) as total_products FROM products;

-- Mostrar usuarios creados
SELECT 'USUARIOS CREADOS:' as info;
SELECT id, first_name, last_name, email, enabled FROM users;

-- Mostrar roles asignados
SELECT 'ROLES ASIGNADOS:' as info;
SELECT u.email, r.name as role 
FROM users u 
JOIN user_roles ur ON u.id = ur.user_id 
JOIN roles r ON ur.role_id = r.id;
