# Gestor de Tareas Inteligente

Aplicación web de gestión de tareas con soporte de IA para descomponer tareas en subtareas, inspirada en Microsoft To-Do. Backend en **Java 25 + Spring Boot**, frontend en **Angular**.

## Stack

- **Backend**: Spring Boot 4, Spring Data JPA (Hibernate), MySQL 8, Flyway (migraciones), OpenAI API (subtareas con IA).
- **Frontend**: Angular 21 (standalone components, signals, Reactive Forms).
- **Tests**: JUnit 5 + MockMvc + Testcontainers (MySQL efímero, no requiere una base de datos local para correr los tests).
- **Infra local**: Docker Compose (MySQL + backend + frontend detrás de nginx).

## Estructura del proyecto

```
├── dev/                    # Backend (Spring Boot)
│   ├── src/main/java/com/languageiaapp/dev/
│   │   ├── controller/       # Endpoints REST
│   │   ├── service/          # Lógica de negocio (TaskService, OpenAIClient)
│   │   ├── mapper/           # Entity -> DTO
│   │   ├── repository/       # Spring Data JPA
│   │   ├── entity/           # Entidades JPA
│   │   ├── dto/               # Request/Response
│   │   ├── enums/            # TaskPriority, TaskStatus
│   │   ├── security/         # Usuario fijo (sin login real todavía)
│   │   └── exception/        # Manejo global de errores
│   ├── src/main/resources/
│   │   ├── db/migration/     # Migraciones Flyway (V1__init_schema.sql, ...)
│   │   └── application.properties
│   ├── src/test/java/.../    # Tests de integración (Testcontainers)
│   ├── Dockerfile
│   ├── Historias_de_usuario.md
│   └── tickets/
├── frontend/                # Frontend (Angular)
│   ├── src/app/
│   │   ├── features/tasks/   # Feature de tareas (componente, servicio, modelo)
│   │   └── environments/     # environment.ts / environment.prod.ts
│   ├── Dockerfile
│   └── nginx.conf
├── docs/screenshots/
├── docker-compose.yml
└── .env.example
```

## Funcionalidades

| Historia | Estado |
| :--- | :--- |
| Crear tarea | ✅ Implementado |
| Listar tareas | ✅ Implementado |
| Generar subtareas con IA | ✅ Implementado |
| Eliminar tarea | 🔶 Sin diálogo de confirmación |
| Asignar prioridad | 🔶 Solo al crear (no editable aún) |
| Editar tarea | ⬜ Pendiente |
| Marcar como completada | ⬜ Pendiente |
| Filtrar por estado | ⬜ Pendiente |
| IA: sugerir prioridad | ⬜ Pendiente |
| IA: resumir tarea | ⬜ Pendiente |
| Registro / Login | ⬜ Pendiente (usuario fijo simulado) |

El detalle de cada historia está en [Historias_de_usuario.md](dev/Historias_de_usuario.md) y el seguimiento de tickets en [tickets/](dev/tickets/).

## Requisitos

- Java 25 (o usar el wrapper `mvnw` incluido)
- Node.js 20+ y npm
- MySQL 8 en local **o** Docker Desktop

## Cómo correr el proyecto

### Opción A — Docker Compose (todo en un comando)

```bash
docker compose up --build
```

Esto levanta MySQL, el backend (`:8085`) y el frontend servido por nginx (`:4200`, con `/api` proxeado al backend). Configura las variables en un archivo `.env` a partir de [.env.example](.env.example) (por ejemplo `OPENAI_API_KEY` para que la generación de subtareas use IA real).

### Opción B — Backend y frontend por separado

**Backend** (requiere MySQL local en `localhost:3306`, base `languageiadb`, usuario/clave según [application.properties](dev/src/main/resources/application.properties)):

```bash
cd dev
./mvnw spring-boot:run
```

El esquema lo crea Flyway automáticamente al arrancar (ver `dev/src/main/resources/db/migration/`).

**Frontend**:

```bash
cd frontend
npm install
npm start
```

Disponible en `http://localhost:4200`.

## Variables de entorno

| Variable | Dónde | Descripción |
| :--- | :--- | :--- |
| `OPENAI_API_KEY` | Backend | Habilita la generación de subtareas con IA real. Sin ella, el sistema cae a un split simple del texto. |
| `MYSQL_ROOT_PASSWORD` | docker-compose | Password de MySQL (default `1234`). |

## Tests

```bash
cd dev
./mvnw test
```

Los tests de integración levantan su propio contenedor MySQL vía **Testcontainers** — no necesitas tener MySQL corriendo, pero sí **Docker Desktop activo**.

## Capturas

<!-- Reemplaza estas rutas con tus propias capturas en docs/screenshots/ -->

### Lista de tareas
![Lista de tareas](docs/screenshots/tasks-list.png)

### Crear tarea
![Crear tarea](docs/screenshots/create-task.png)

### Subtareas generadas con IA
![Subtareas con IA](docs/screenshots/ai-subtasks.png)
