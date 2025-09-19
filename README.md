# 🚀 SERFINSA - Aplicación Web Full Stack

## 📋 Descripción del Proyecto

Aplicación web desarrollada como prueba técnica que incluye:
- **Frontend:** Angular 19 con Material Design
- **Backend:** Spring Boot (Java 17) con Spring Security
- **Base de Datos:** MySQL con JPA/Hibernate
- **Autenticación:** JWT con roles y permisos

## 🛠️ Tecnologías Utilizadas

### Backend
- **Java 17**
- **Spring Boot 3.5.6**
- **Spring Security** con JWT
- **Spring Data JPA** con Hibernate
- **MySQL Connector**
- **BCrypt** para encriptación de contraseñas
- **Maven** como gestor de dependencias

### Frontend
- **Angular 19**
- **Angular Material** para UI
- **RxJS** para programación reactiva
- **TypeScript**
- **Angular Guards** para protección de rutas
- **HTTP Interceptors** para autenticación

### Base de Datos
- **MySQL 8.0+**
- **MySQL Workbench** para administración

## 🚀 Instalación y Configuración

### Prerrequisitos
- Java 17 o superior
- Node.js 18+ y npm
- MySQL Server 8.0+
- MySQL Workbench

### 1. Configurar Base de Datos

1. Abre **MySQL Workbench**
2. Crea conexión:
   - Hostname: `localhost`
   - Port: `3306`
   - Username: `root`
   - Password: `admin123`

3. Ejecuta los scripts en orden:
   ```sql
   -- 1. Crear base de datos y tablas
   database/01_create_database_workbench.sql
   
   -- 2. Insertar datos iniciales
   database/02_insert_initial_data_workbench.sql
   
   -- 3. Crear usuarios de prueba (opcional)
   database/03_create_test_users_workbench.sql
   ```

### 2. Configurar Backend

```bash
cd backend
./mvnw clean install
./mvnw spring-boot:run
```

El backend estará disponible en: `http://localhost:8080`

### 3. Configurar Frontend

```bash
cd frontend-serfinsa
npm install
ng serve
```

El frontend estará disponible en: `http://localhost:4200`

## 🔐 Credenciales de Acceso

### Usuario Administrador
- **Email:** `admin@serfinsa.com`
- **Contraseña:** `admin123`
- **Rol:** `ADMIN` (acceso total)

### Usuarios de Prueba
- **Email:** `juan.perez@serfinsa.com`
- **Contraseña:** `password`
- **Rol:** `USER` (acceso limitado)

- **Email:** `maria.gonzalez@serfinsa.com`
- **Contraseña:** `password`
- **Rol:** `USER` (acceso limitado)

## 📱 Funcionalidades Implementadas

### 🔒 Autenticación y Seguridad
- ✅ Login con email y contraseña
- ✅ JWT para autenticación stateless
- ✅ BCrypt para encriptación de contraseñas
- ✅ Autorización basada en roles (ADMIN/USER)
- ✅ Guards en Angular para rutas protegidas
- ✅ Interceptor HTTP para tokens automáticos
- ✅ Logout con limpieza de tokens

### 📦 Gestión de Productos
- ✅ **CRUD completo:** Crear, Leer, Actualizar, Eliminar
- ✅ **Campos del producto:**
  - Nombre (obligatorio)
  - Descripción
  - Precio (validación > 0)
  - Stock (validación ≥ 0)
  - Tipo de producto (categoría)
- ✅ **Validaciones frontend:**
  - Campos obligatorios
  - Validación de precios
  - Validación de stock
  - Formularios reactivos
- ✅ **Funcionalidades adicionales:**
  - Búsqueda por nombre
  - Filtro por tipo de producto
  - Paginación
  - Mensajes de confirmación

### 🎨 Interfaz de Usuario
- ✅ **Material Design** con Angular Material
- ✅ **Responsive** para diferentes dispositivos
- ✅ **Formularios validados** con mensajes de error
- ✅ **Loading states** y spinners
- ✅ **Snackbar notifications** para feedback
- ✅ **Confirmación de eliminación** con diálogos

## 🏗️ Arquitectura del Proyecto

### Backend (Spring Boot)
```
src/main/java/com/serfinsa/backend/
├── controllers/          # Controladores REST
├── models/
│   ├── entities/        # Entidades JPA
│   └── dtos/           # Data Transfer Objects
├── repositories/        # Repositorios JPA
├── services/           # Lógica de negocio
├── security/           # Configuración de seguridad
└── utils/              # Utilidades y excepciones
```

### Frontend (Angular)
```
src/app/
├── components/
│   ├── login/          # Componente de login
│   ├── producto-form/  # Formulario de productos
│   └── producto-list/  # Lista de productos
├── guards/             # Guards de autenticación
├── interceptors/       # Interceptores HTTP
├── models/             # Interfaces TypeScript
├── services/           # Servicios Angular
└── environments/       # Configuraciones de entorno
```

## 🧪 Pruebas

### Pruebas de Autenticación
- ✅ Login con credenciales válidas
- ✅ Login con credenciales inválidas
- ✅ Logout y limpieza de tokens
- ✅ Acceso a rutas protegidas sin autenticación

### Pruebas de CRUD de Productos
- ✅ Crear producto con validaciones
- ✅ Listar productos con filtros
- ✅ Actualizar producto existente
- ✅ Eliminar producto con confirmación
- ✅ Validaciones de permisos por rol

## 📚 Documentación API

La documentación de la API está disponible en Swagger UI:
- **URL:** `http://localhost:8080/swagger-ui.html`

## 🔧 Configuración de Desarrollo

### Variables de Entorno
- **Backend:** `application.properties`
- **Frontend:** `src/environments/environment.ts`

### Base de Datos
- **URL:** `jdbc:mysql://localhost:3306/serfinsa`
- **Usuario:** `root`
- **Contraseña:** `admin123`

## 📝 Notas Técnicas

### Seguridad
- Las contraseñas se almacenan con hash BCrypt
- Los tokens JWT tienen expiración configurada
- Los endpoints están protegidos por roles
- CORS configurado para desarrollo

### Base de Datos
- Usa `utf8mb4` para soporte completo de Unicode
- Índices creados para optimizar consultas
- Relaciones con claves foráneas apropiadas
- Timestamps automáticos (created_at, updated_at)

## 🚀 Despliegue

### Backend
```bash
./mvnw clean package
java -jar target/backend-0.0.1-SNAPSHOT.war
```

### Frontend
```bash
ng build --prod
# Servir archivos de dist/ con servidor web
```

## 📞 Soporte

Para cualquier consulta o problema:
1. Revisar la documentación en `database/README_MySQL_Workbench.md`
2. Verificar logs del backend en consola
3. Revisar la consola del navegador para errores del frontend

---

**Desarrollado como prueba técnica para SERFINSA** 🏢