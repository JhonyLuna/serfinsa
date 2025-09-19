# 🚀 Guía de Instalación - SERFINSA

## 📋 Prerrequisitos

Antes de comenzar, asegúrate de tener instalado:

- **Java 17** o superior
- **Node.js 18** o superior  
- **MySQL 8.0** o superior
- **Maven 3.6** o superior
- **Angular CLI 19**

### Verificar Instalaciones

```bash
# Verificar Java
java -version

# Verificar Node.js
node --version

# Verificar npm
npm --version

# Verificar Angular CLI
ng version

# Verificar Maven
mvn --version

# Verificar MySQL
mysql --version
```

## 🗄️ Paso 1: Configuración de la Base de Datos

### 1.1 Crear la Base de Datos

```bash
# Conectar a MySQL
mysql -u root -p

# Ejecutar el script de creación
source /ruta/al/proyecto/database/01_create_database.sql;

# Ejecutar el script de datos de ejemplo
source /ruta/al/proyecto/database/02_sample_data.sql;

# Verificar que se crearon las tablas
USE serfinsa;
SHOW TABLES;
```

### 1.2 Verificar Datos

```sql
-- Verificar usuarios
SELECT * FROM users;

-- Verificar productos
SELECT * FROM products;

-- Verificar tipos de producto
SELECT * FROM product_types;
```

## 🔧 Paso 2: Configuración del Backend

### 2.1 Navegar al Directorio

```bash
cd backend
```

### 2.2 Configurar Base de Datos

Editar `src/main/resources/application.properties`:

```properties
# Configuración de la base de datos
spring.datasource.url=jdbc:mysql://localhost:3306/serfinsa
spring.datasource.username=root
spring.datasource.password=TU_PASSWORD_AQUI

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

# JWT Configuration
jwt.secret=mySecretKey123456789012345678901234567890
jwt.expiration=86400000
```

### 2.3 Compilar y Ejecutar

```bash
# Limpiar y compilar
./mvnw clean install

# Ejecutar la aplicación
./mvnw spring-boot:run
```

### 2.4 Verificar Backend

- Abrir navegador en: `http://localhost:8080`
- Verificar Swagger UI: `http://localhost:8080/swagger-ui.html`
- Verificar que la aplicación esté corriendo sin errores

## 🎨 Paso 3: Configuración del Frontend

### 3.1 Navegar al Directorio

```bash
cd frontend-serfinsa
```

### 3.2 Instalar Dependencias

```bash
# Instalar paquetes npm
npm install

# Si hay problemas con versiones, usar:
npm install --legacy-peer-deps
```

### 3.3 Configurar Variables de Entorno

Verificar `src/environments/environment.ts`:

```typescript
export const environment = {
  production: false,
  apiUrl: 'http://localhost:8080'
};
```

### 3.4 Ejecutar Frontend

```bash
# Ejecutar en modo desarrollo
ng serve

# O con puerto específico
ng serve --port 4200
```

### 3.5 Verificar Frontend

- Abrir navegador en: `http://localhost:4200`
- Verificar que la página de login se cargue correctamente

## 🔐 Paso 4: Probar la Aplicación

### 4.1 Login Inicial

1. Ir a `http://localhost:4200`
2. Usar las credenciales:
   - **Email:** admin@serfinsa.com
   - **Contraseña:** admin123

### 4.2 Funcionalidades a Probar

1. **Login/Logout**
   - Iniciar sesión con credenciales válidas
   - Verificar redirección a lista de productos
   - Probar logout

2. **Gestión de Productos**
   - Ver lista de productos
   - Crear nuevo producto
   - Editar producto existente
   - Eliminar producto
   - Buscar productos
   - Filtrar por tipo

3. **Validaciones**
   - Probar campos obligatorios
   - Probar validaciones de precio y stock
   - Probar mensajes de error

## 🐛 Solución de Problemas

### Error de Conexión a Base de Datos

```bash
# Verificar que MySQL esté corriendo
sudo service mysql start

# Verificar conexión
mysql -u root -p -e "SELECT 1;"
```

### Error de Puerto en Uso

```bash
# Backend (puerto 8080)
lsof -ti:8080 | xargs kill -9

# Frontend (puerto 4200)
lsof -ti:4200 | xargs kill -9
```

### Error de Dependencias Angular

```bash
# Limpiar cache
npm cache clean --force

# Eliminar node_modules y reinstalar
rm -rf node_modules package-lock.json
npm install
```

### Error de Compilación Java

```bash
# Limpiar Maven
./mvnw clean

# Reinstalar dependencias
./mvnw dependency:resolve
```

## 📊 Verificación de Instalación

### Checklist de Verificación

- [ ] MySQL corriendo y base de datos creada
- [ ] Backend compilando sin errores
- [ ] Backend ejecutándose en puerto 8080
- [ ] Swagger UI accesible
- [ ] Frontend instalando dependencias correctamente
- [ ] Frontend ejecutándose en puerto 4200
- [ ] Login funcionando con credenciales por defecto
- [ ] Lista de productos cargando
- [ ] CRUD de productos funcionando

### URLs de Verificación

- **Backend API:** http://localhost:8080
- **Swagger UI:** http://localhost:8080/swagger-ui.html
- **Frontend:** http://localhost:4200
- **Login:** http://localhost:4200/login

## 🚀 Comandos Rápidos

### Iniciar Todo el Proyecto

```bash
# Terminal 1 - Backend
cd backend
./mvnw spring-boot:run

# Terminal 2 - Frontend  
cd frontend-serfinsa
ng serve
```

### Detener Todo

```bash
# Ctrl+C en ambas terminales
# O usar:
pkill -f "spring-boot:run"
pkill -f "ng serve"
```

## 📝 Notas Importantes

1. **Puertos:** Asegúrate de que los puertos 8080 y 4200 estén libres
2. **Base de Datos:** La contraseña de MySQL debe coincidir en `application.properties`
3. **Versiones:** Usar las versiones exactas especificadas en los prerrequisitos
4. **Firewall:** Verificar que no haya bloqueos de firewall en los puertos utilizados

## 🆘 Soporte

Si encuentras problemas durante la instalación:

1. Verificar logs del backend en la consola
2. Verificar logs del frontend en la consola del navegador (F12)
3. Verificar que todos los servicios estén corriendo
4. Revisar la documentación del README.md principal

---

**¡Instalación completada! 🎉**

Ahora puedes comenzar a usar la aplicación SERFINSA.
