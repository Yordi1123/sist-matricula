# Sistema de Gestión de Matrículas — I.E. Experimental (UNS)

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1.0-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring_Security-BCrypt-6DB33F?style=for-the-badge&logo=springsecurity&logoColor=white)
![Spring Data JPA](https://img.shields.io/badge/Spring_Data_JPA-Hibernate-59666C?style=for-the-badge&logo=hibernate&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-SSR-005F0F?style=for-the-badge&logo=thymeleaf&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)
![Bootstrap](https://img.shields.io/badge/Bootstrap-5.3-7952B3?style=for-the-badge&logo=bootstrap&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=for-the-badge&logo=docker&logoColor=white)

Aplicación web institucional para la gestión integral de matrículas escolares de la **Institución Educativa Experimental de la Universidad Nacional del Santa (Nuevo Chimbote, Perú)**, diseñada con arquitectura en capas y desplegable mediante contenedores Docker.

---

## Características principales

- **Landing Page Institucional (`/`):** Portal público con oferta educativa (Inicial, Primaria y Secundaria), flujo de matrícula y acceso a la intranet.
- **Autenticación Segura (`/login`):** Control de acceso con **Spring Security**, contraseñas cifradas con **BCrypt** en PostgreSQL y protección CSRF.
- **Panel Administrativo (`/admin`):** Dashboard con indicadores KPI en tiempo real (apoderados, estudiantes por nivel, distribución por estado y recaudación acumulada).
- **Gestión CRUD Completa:**
  - **Apoderados (`/apoderados`):** Registro, edición, búsqueda y eliminación de padres/tutores.
  - **Estudiantes (`/estudiantes`):** Gestión de alumnos por nivel y grado vinculados a su apoderado.
  - **Matrículas (`/matriculas`):** Registro de matrícula escolar y seguimiento de estados (`PENDIENTE`, `PAGADO`, `VALIDADO`, `CONCLUIDO`, `ANULADO`).

---

## Instalación rápida (Docker)

### Prerrequisitos
- [Docker Desktop](https://www.docker.com/products/docker-desktop/) (incluye Docker Compose v2).
- Puertos `8081` y `5432` disponibles (si tienes PostgreSQL instalado localmente, detén el servicio antes de continuar).

### 1. Clonar el repositorio
```bash
git clone https://github.com/Yordi1123/sist-matricula.git
cd sist-matricula
```

### 2. Configurar variables de entorno
Crea tu archivo `.env` a partir de la plantilla incluida y define tus propias contraseñas:

```bash
# Linux / macOS / Git Bash
cp .env.example .env

# Windows (PowerShell)
Copy-Item .env.example .env
```

Edita `.env` y reemplaza los valores obligatorios (`POSTGRES_PASSWORD` y `APP_ADMIN_PASSWORD`) antes de iniciar los contenedores.

| Variable | Descripción | Obligatoria |
| :--- | :--- | :---: |
| `POSTGRES_DB` | Nombre de la base de datos PostgreSQL | No |
| `POSTGRES_USER` | Usuario de PostgreSQL | No |
| `POSTGRES_PASSWORD` | Contraseña de PostgreSQL | **Sí** |
| `POSTGRES_PORT` | Puerto expuesto en el host (por defecto `5432`) | No |
| `APP_PORT` | Puerto HTTP de la aplicación (por defecto `8081`) | No |
| `APP_ADMIN_USERNAME` | Usuario administrador inicial del panel | No |
| `APP_ADMIN_PASSWORD` | Contraseña inicial del administrador | **Sí** |
| `ADMINER_PORT` | Puerto de Adminer al usar `--profile tools` (por defecto `8082`) | No |

### 3. Construir y levantar los contenedores
```bash
# Aplicación + PostgreSQL
docker compose up -d --build

# Opcional: incluir Adminer para administrar la BD desde el navegador
docker compose --profile tools up -d --build
```

### 4. Verificar y acceder
Comprueba que los servicios estén en estado `healthy`:
```bash
docker compose ps
```

Accesos locales (ajustar puerto si modificaste `APP_PORT` o `ADMINER_PORT`):
- **Landing Page:** `http://localhost:8081/`
- **Acceso Administrativo:** `http://localhost:8081/login` *(usa el usuario y contraseña definidos en tu `.env`)*
- **Dashboard:** `http://localhost:8081/admin`
- **Estado del servicio:** `http://localhost:8081/actuator/health`
- **Adminer** *(solo con `--profile tools`)*: `http://localhost:8082/`

---

## Comandos útiles

```bash
# Ver logs en tiempo real de la aplicación
docker compose logs -f app

# Detener contenedores conservando los datos
docker compose down

# Detener contenedores y reiniciar la base de datos desde cero
docker compose down -v
```

---

## Ejecución local sin Docker (opcional)

Requiere **JDK 21** y una instancia de **PostgreSQL** con la base de datos creada. Define las variables de entorno `SPRING_DATASOURCE_PASSWORD` y `APP_ADMIN_PASSWORD` en tu sesión y ejecuta:

```bash
# Linux / macOS
./mvnw spring-boot:run

# Windows (PowerShell)
.\mvnw.cmd spring-boot:run
```
