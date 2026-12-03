# I.E. Experimental — Sistema de Gestión de Matrículas

Aplicación web desarrollada con **Spring Boot 4.1.0**, **Java 21**, **Thymeleaf**, **Spring Data JPA** y **PostgreSQL**, containerizada con **Docker** y **Docker Compose**.

## Módulos principales
- **Apoderados** (`/apoderados`): registro, edición y listado de apoderados.
- **Estudiantes** (`/estudiantes`): gestión de estudiantes asociados a un apoderado.
- **Matrículas** (`/matriculas`): registro de matrículas y control de estados (`PENDIENTE`, `PAGADO`, `VALIDADO`, `CONCLUIDO`, `ANULADO`).

---

## Ejecución con Docker (recomendada)

### Prerrequisitos
- [Docker Desktop](https://www.docker.com/products/docker-desktop/) (incluye Docker Compose v2).
- Puertos `8081` y `5432` libres (si tienes PostgreSQL local instalado en Windows, detén el servicio antes de levantar los contenedores):
  ```powershell
  Get-Service *postgres* | Stop-Service
  ```

### 1. Clonar el repositorio
```powershell
git clone https://github.com/Yordi1123/sist-matricula.git
cd sist-matricula
```

### 2. Configurar variables de entorno (opcional)
Copia la plantilla `.env.example` a `.env` y personaliza tus credenciales o puertos si lo deseas:
```powershell
Copy-Item .env.example .env
```
*(Si omites este paso, `compose.yaml` usará los valores por defecto: BD `db_iexperimental`, usuario `postgres`, contraseña `postgres`.)*

### 3. Construir y levantar los contenedores

Solo aplicación + PostgreSQL:
```powershell
docker compose up -d --build
```

Aplicación + PostgreSQL + **Adminer** (interfaz web para gestionar la BD):
```powershell
docker compose --profile tools up -d --build
```

### 4. Verificar estado y acceder
```powershell
docker compose ps
```

Abre en tu navegador:
- **Landing Page Institucional:** http://localhost:8081/
- **Login Administrativo:** http://localhost:8081/login
  - Usuario inicial por defecto: `admin` / Contraseña: `Admin2026*` *(configurable mediante `APP_ADMIN_USERNAME` y `APP_ADMIN_PASSWORD` en `.env`)*
- **Dashboard Administrativo:** http://localhost:8081/admin
- **Healthcheck:** http://localhost:8081/actuator/health
- **Adminer** *(con `--profile tools`)*: http://localhost:8082/ (Sistema: `PostgreSQL`, Servidor: `db`, Usuario/Clave/BD según `.env`)

### Comandos útiles
- Ver logs de la aplicación:
  ```powershell
  docker compose logs -f app
  ```
- Detener contenedores (conservando los datos en el volumen `iexperimental_postgres_data`):
  ```powershell
  docker compose down
  ```
- Detener contenedores y **borrar** los datos para empezar desde cero:
  ```powershell
  docker compose down -v
  ```

---

## Ejecución local sin Docker

Requiere **JDK 21** y **PostgreSQL** en ejecución con la base de datos `db_iexperimental` creada.

```powershell
$env:SPRING_DATASOURCE_PASSWORD="tu_password"
.\mvnw.cmd spring-boot:run
```
