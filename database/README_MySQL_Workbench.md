# 🗄️ Configuración de Base de Datos SERFINSA - MySQL Workbench

## 📋 Requisitos Previos

1. **MySQL Server** instalado y corriendo
2. **MySQL Workbench** instalado
3. **Credenciales de MySQL:**
   - Usuario: `root`
   - Contraseña: `admin123`
   - Puerto: `3306`

## 🚀 Pasos de Instalación

### Paso 1: Conectar a MySQL Workbench
1. Abre **MySQL Workbench**
2. Crea una nueva conexión:
   - **Connection Name:** `SERFINSA Local`
   - **Hostname:** `localhost`
   - **Port:** `3306`
   - **Username:** `root`
   - **Password:** `admin123`
3. Haz clic en **Test Connection** para verificar
4. Haz clic en **OK** para guardar

### Paso 2: Ejecutar Scripts de Base de Datos

#### 2.1 Crear Base de Datos y Tablas
1. Abre la conexión creada
2. Abre el archivo: `database/01_create_database_workbench.sql`
3. Ejecuta el script completo (Ctrl+Shift+Enter)
4. Verifica que aparezca: `Base de datos SERFINSA creada exitosamente`

#### 2.2 Insertar Datos Iniciales
1. Abre el archivo: `database/02_insert_initial_data_workbench.sql`
2. Ejecuta el script completo (Ctrl+Shift+Enter)
3. Verifica que aparezca: `Datos iniciales insertados exitosamente`

#### 2.3 Crear Usuarios de Prueba (Opcional)
1. Abre el archivo: `database/03_create_test_users_workbench.sql`
2. Ejecuta el script completo (Ctrl+Shift+Enter)
3. Verifica que aparezcan los usuarios de prueba

## 🔐 Credenciales de Acceso

### Usuario Administrador
- **Email:** `admin@serfinsa.com`
- **Contraseña:** `admin123`
- **Rol:** `ADMIN`

### Usuarios de Prueba
- **Email:** `juan.perez@serfinsa.com`
- **Contraseña:** `password`
- **Rol:** `USER`

- **Email:** `maria.gonzalez@serfinsa.com`
- **Contraseña:** `password`
- **Rol:** `USER`

## 📊 Estructura de la Base de Datos

### Tablas Principales
- **`users`** - Usuarios del sistema
- **`roles`** - Roles de usuario (ADMIN, USER)
- **`user_roles`** - Relación usuarios-roles
- **`product_types`** - Tipos de producto
- **`products`** - Productos del sistema

### Datos de Ejemplo
- **5 tipos de producto** (Electrónica, Ropa, Alimentos, Hogar, Deportes)
- **6 productos de ejemplo** con diferentes tipos
- **4 usuarios** (1 admin + 3 usuarios de prueba)

## 🔧 Configuración del Backend

El archivo `application.properties` ya está configurado para:
- **URL:** `jdbc:mysql://localhost:3306/serfinsa`
- **Usuario:** `root`
- **Contraseña:** `admin123`
- **Puerto:** `3306`

## ✅ Verificación

### Verificar Conexión
```sql
USE serfinsa;
SELECT 'Conexión exitosa' as resultado;
```

### Verificar Usuarios
```sql
SELECT id, first_name, last_name, email, enabled FROM users;
```

### Verificar Productos
```sql
SELECT p.name, pt.name as tipo, p.price, p.stock 
FROM products p 
LEFT JOIN product_types pt ON p.product_type_id = pt.id;
```

## 🚨 Solución de Problemas

### Error de Conexión
- Verifica que MySQL esté corriendo
- Confirma las credenciales (usuario: `root`, contraseña: `admin123`)
- Verifica que el puerto 3306 esté disponible

### Error de Permisos
- Asegúrate de que el usuario `root` tenga permisos completos
- Si usas otro usuario, actualiza `application.properties`

### Error de Base de Datos
- Verifica que la base de datos `serfinsa` se haya creado
- Ejecuta los scripts en el orden correcto (01, 02, 03)

## 📝 Notas Importantes

1. **Contraseñas:** Todas las contraseñas están hasheadas con BCrypt
2. **Charset:** La base de datos usa `utf8mb4` para soporte completo de Unicode
3. **Índices:** Se crearon índices para mejorar el rendimiento
4. **Relaciones:** Las tablas tienen relaciones con claves foráneas apropiadas

## 🎯 Próximos Pasos

1. Ejecutar los scripts en MySQL Workbench
2. Iniciar el backend Spring Boot
3. Iniciar el frontend Angular
4. Probar el login con las credenciales proporcionadas
