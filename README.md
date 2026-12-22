# Sistema de Gestión de Reservas de Citas Médicas

Proyecto del curso **Desarrollo de Software I** — Escuela Profesional de Ingeniería Informática y Sistemas (**EPIIS - UNAMBA**).

## Arquitectura del Proyecto

```text
sistema-gestion-citas-medicas/
├── backend/    # API REST con Spring Boot, JPA/Hibernate, MySQL, CORS y JWT
└── frontend/   # Aplicación web SPA con Angular (Standalone + Lazy Loading) y Bootstrap 5
```

## Funcionalidades Principales

### Backend (`backend/`)
- **Base de datos MySQL (`bd_citas_medicas`)** creada automáticamente al iniciar.
- **Entidades JPA:** `Usuario`, `Especialidad` y `CitaMedica` (relación ManyToOne con especialidad).
- **Seguridad con JWT:** Inicio de sesión (`/api/auth/login`), renovación de token (`/api/auth/refresh`) y filtro `JwtFilter`.
- **CORS habilitado:** Permite peticiones desde Angular (`http://localhost:4200`).
- **Estandarización de excepciones:** `GlobalExceptionHandler` devuelve respuestas JSON claras ante errores 400, 404 y 500.
- **Datos iniciales automáticos:** Crea el usuario administrador (`admin` / `123456`), especialidades y citas de ejemplo si la base de datos está vacía.

### Endpoints REST (`http://localhost:8080`)
| Módulo | Método | Ruta | Descripción |
|---|---|---|---|
| Autenticación | `POST` | `/api/auth/login` | Inicia sesión y devuelve el token JWT |
| Autenticación | `POST` | `/api/auth/refresh` | Renueva un token JWT |
| Usuarios | `GET / POST / PUT / DELETE` | `/api/usuarios` | Gestión de usuarios del sistema |
| Especialidades | `GET / POST / PUT / DELETE` | `/api/especialidades` | Gestión de especialidades médicas |
| Citas Médicas | `GET / POST / DELETE` | `/api/citas` | Registro y listado de reservas de citas |
| Citas Médicas | `PATCH` | `/api/citas/{id}/estado` | Cambia el estado (`PROGRAMADA`, `ATENDIDA`, `CANCELADA`) |

### Frontend (`frontend/`)
- **Angular Standalone + Lazy Loading** (`loadComponent` en `app.routes.ts`).
- **Bootstrap 5 y Bootstrap Icons** configurados en `angular.json`.
- **Módulos:** Inicio (panel principal), Login (JWT), Usuarios, Especialidades y Citas Médicas.

## Cómo ejecutar el proyecto

### 1. Ejecutar el Backend (Spring Boot)
Asegúrate de tener MySQL encendido y ejecuta en la carpeta `backend`:
```bash
cd backend
./mvnw spring-boot:run
```
También puedes abrir la carpeta `backend` directamente desde **Spring Tools for Eclipse**.

### 2. Ejecutar el Frontend (Angular)
En otra terminal, dentro de la carpeta `frontend`:
```bash
cd frontend
npm install
npm start
```
Luego abre en tu navegador: `http://localhost:4200`

### Credenciales de prueba
- **Usuario:** `admin`
- **Contraseña:** `123456`
