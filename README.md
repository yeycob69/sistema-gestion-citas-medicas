# Sistema de Gestión de Reservas de Citas Médicas

Proyecto del curso **Desarrollo de Software I** — Escuela Profesional de Ingeniería Informática y Sistemas (**EPIIS - UNAMBA**).

## Arquitectura del Proyecto

```text
sistema-gestion-citas-medicas/
├── backend/    # API REST con Spring Boot, JPA/Hibernate, MariaDB/MySQL, CORS y JWT con Roles
├── frontend/   # Aplicación web SPA con Angular 17 (Standalone, Lazy Loading, Guards e Interceptor JWT)
└── postman/    # Colección de pruebas REST y autenticación Bearer JWT
```

## Control de Acceso por Roles (JWT + Spring Security + Angular Guards)
- **Inicio de sesión obligatorio:** Ningún módulo es accesible sin autenticarse primero en `/login`.
- **Administrador (`ADMIN`):**
  - Acceso completo a **Usuarios**, **Especialidades y Médicos** y **Citas Médicas**.
  - Único rol autorizado para crear/eliminar usuarios, agregar/eliminar especialidades, asignar médicos y eliminar citas definitivamente.
  - La cuenta principal `admin` y la sesión activa están protegidas contra eliminación.
- **Recepcionista (`RECEPCION`):**
  - **Sin acceso** al módulo de Usuarios (oculto en la interfaz, bloqueado por `adminGuard` y rechazado con `403 Forbidden` en el backend).
  - Consulta de **Especialidades y Médicos** en modo solo lectura.
  - Agenda **Citas Médicas** seleccionando especialidad y médico disponible, y actualiza estados (`PROGRAMADA`, `ATENDIDA`, `CANCELADA`).

## Endpoints REST (`http://localhost:8080`)
| Módulo | Método | Ruta | Permiso |
|---|---|---|---|
| Autenticación | `POST` | `/api/auth/login` | Público (genera JWT) |
| Autenticación | `POST` | `/api/auth/refresh` | Token Bearer |
| Usuarios | `GET / POST / PUT / DELETE` | `/api/usuarios` | Solo `ADMIN` |
| Especialidades | `GET` | `/api/especialidades` | `ADMIN` y `RECEPCION` |
| Especialidades | `POST / PUT / DELETE` | `/api/especialidades` | Solo `ADMIN` |
| Médicos | `GET` | `/api/medicos/especialidad/{id}` | `ADMIN` y `RECEPCION` |
| Médicos | `POST / DELETE` | `/api/medicos` | Solo `ADMIN` |
| Citas Médicas | `GET / POST / PATCH` | `/api/citas` | `ADMIN` y `RECEPCION` |
| Citas Médicas | `DELETE` | `/api/citas/{id}` | Solo `ADMIN` |

## Cómo ejecutar el proyecto

### 1. Backend (Spring Boot)
```bash
cd backend
./mvnw spring-boot:run
```

### 2. Frontend (Angular)
```bash
cd frontend
npm install
npm start
```
Abrir en el navegador: `http://localhost:4200`
