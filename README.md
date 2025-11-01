# CrediYA 🚀💳

[![Actions Status](https://img.shields.io/github/actions/workflow/status/urfavsebxs/CrediYa/ci.yml?branch=master)](https://github.com/urfavsebxs/CrediYa/actions)
[![Último commit](https://img.shields.io/github/last-commit/urfavsebxs/CrediYa)](https://github.com/urfavsebxs/CrediYa/commits)
[![Tamaño del repo](https://img.shields.io/github/repo-size/urfavsebxs/CrediYa)](https://github.com/urfavsebxs/CrediYa)
[![Lenguaje](https://img.shields.io/github/languages/top/urfavsebxs/CrediYa)](https://github.com/urfavsebxs/CrediYa)


> Proyecto de ejemplo realizado en el curso PRAGMA: una API REST mínima llamada **CrediYA** para gestionar solicitudes de préstamo.

✨ Características principales

- API REST en Java (Spring Boot)
- CRUD básico para solicitudes de préstamo
- Arquitectura con capas: controller, service/facade, repository, entity

## Estructura del proyecto 🗂️

Contenido principal bajo `src/main/java/com/example/creditstats`:

- `controller/` - Controladores REST (p. ej. `SolicitudPrestamoController` que expone `/solicitud`)
- `entity/` - Entidades JPA (p. ej. `SolicitudPrestamoEntity`)
- `facade/` - Fachada que agrupa la lógica del servicio
- `repository/` - Repositorios para persistencia
- `service/` - Implementación de las operaciones CRUD

## Requisitos ✅

- JDK 17+ (o versión usada en el proyecto)
- Maven (se incluye wrapper `mvnw`)
- Base de datos configurada si usas JPA/H2/MySQL (según `application.properties`)

## Cómo ejecutar (desarrolllo) 🛠️

Desde la raíz del proyecto:

```bash
# Ejecutar con el wrapper de Maven (Linux/macOS)
./mvnw spring-boot:run

# Ejecutar tests
./mvnw test
```

La aplicación levantará un servidor (por defecto en http://localhost:8080) si la configuración por defecto de Spring Boot está activa.

## Endpoints principales 🔌

Controlador principal: `SolicitudPrestamoController` mapea en `/solicitud`.

- GET /solicitud — Obtener todas las solicitudes
- GET /solicitud/{id} — Obtener solicitud por id
- POST /solicitud — Crear nueva solicitud
- PUT /solicitud/{id} — Actualizar solicitud
- DELETE /solicitud/{id} — Eliminar solicitud

Ejemplo JSON para POST/PUT (campos según `SolicitudPrestamoEntity`):

```json
{
	"idSolicitud": 1,
	"monto": 10000,
	"plazo": "12 meses",
	"email": "cliente@example.com",
	"idEstado": "PENDIENTE",
	"idTipoPrestamo": "PERSONAL"
}
```

Ejemplo curl (crear):

```bash
curl -X POST http://localhost:8080/solicitud \
	-H "Content-Type: application/json" \
	-d '{"idSolicitud":1,"monto":10000,"plazo":"12 meses","email":"test@example.com","idEstado":"PENDIENTE","idTipoPrestamo":"PERSONAL"}'
```

## Tests 🧪

Se incluyen tests de ejemplo en `src/test/java`.

```bash
./mvnw test
```

## Buenas prácticas y notas 📚

- Revisa `src/main/resources/application.properties` para configurar la conexión a BD.
- Las entidades usan JPA/Jakarta Persistence; adapta el dialecto y el driver según la BD objetivo.
- Para producción, añade validaciones DTO, manejo de excepciones más robusto y seguridad (OAuth2/JWT).

## Contribuir 🤝

Si estás en el curso PRAGMA y quieres mejorar el proyecto:

1. Haz un fork/branch
2. Crea commits claros
3. Abre un pull request con descripción de cambios

## Créditos y licencia 📜

Proyecto de ejemplo para el curso PRAGMA. Añade aquí la licencia si procede.

---

