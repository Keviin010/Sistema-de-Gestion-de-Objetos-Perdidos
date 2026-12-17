# Sistema de Gestión de Objetos Perdidos

API REST para registrar los objetos hallados en un campus universitario, custodiarlos y entregarlos a sus dueños.

## Funcionalidades

- Registro de objetos con categoría, lugar y fecha del hallazgo.
- Búsqueda por estado, categoría, ubicación y rango de fechas.
- Flujo de estados: `ENCONTRADO` → `EN_CUSTODIA` → `RECLAMADO`.
- Reclamos: al verificar uno se entrega el objeto y se rechazan los demás.
- Historial de entregas: los reclamos verificados conservan su fecha de resolución.
- Gestión de personas, categorías y ubicaciones.

## Tecnologías

Java 21 · Spring Boot 4 · Spring Data JPA · MySQL 8.4 · Flyway · Maven · Docker

## Arquitectura

```
src/main/java/com/objetos/perdidos/
├── controller/   # Endpoints REST
├── service/      # Reglas de negocio y transacciones
├── repository/   # Acceso a datos
├── model/        # Entidades
├── dto/          # Datos de entrada y salida
└── exception/    # Manejo de errores
src/main/resources/db/migration/   # Script de la base de datos
```

## Cómo ejecutarlo

Con Docker Desktop abierto:

```bash
docker compose up --build
```

La primera vez tarda unos minutos porque descarga las dependencias, compila y ejecuta las pruebas.

Luego abre <http://localhost:8080/swagger-ui.html> para probar la API desde el navegador.

Para detenerlo usa `Ctrl + C`.

### Sin ejecutar la aplicación en Docker

Requiere JDK 21 y Maven:

```bash
docker compose up -d db
mvn spring-boot:run
```

Las variables `DB_URL`, `DB_USER` y `DB_PASSWORD` permiten usar otra base de datos.

## Endpoints principales

| Método | Ruta | Acción |
|---|---|---|
| `POST` | `/api/objetos` | Registrar un hallazgo |
| `GET` | `/api/objetos?estado=&categoriaId=&ubicacionId=&desde=&hasta=` | Buscar |
| `PATCH` | `/api/objetos/{id}/custodia` | Recibir en custodia |
| `POST` | `/api/reclamos` | Crear un reclamo |
| `PATCH` | `/api/reclamos/{id}/verificar` | Aprobar y entregar |
| `PATCH` | `/api/reclamos/{id}/rechazar` | Rechazar |
| `GET` | `/api/reclamos?estado=VERIFICADO` | Historial de entregas |

## Pruebas

```bash
mvn test
```

Usan una base de datos H2 en memoria.

## Pendiente

- Autenticación y roles (hoy cualquiera que acceda a la API puede verificar reclamos).
- Paginación de los listados.
- Interfaz web.
