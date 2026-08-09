# Simulador de Pasajes - Arquitectura de microservicios

Proyecto de aprendizaje de microservicios con Java, Spring Boot y Apache Kafka.
Contiene 3 microservicios de dominio y un API Gateway, generados a partir de
`arquitectura_simulador_pasajes.txt`. **No incluye lógica de negocio ni de
simulación**: solo estructura, persistencia en JSON, endpoints REST CRUD y el
cableado de comunicación por eventos entre servicios.

## Servicios

| Servicio           | Puerto | Descripción                                                          |
|---------------------|--------|-----------------------------------------------------------------------|
| `colectivos-service` | 8081   | Ciudades, líneas, paradas, recorridos, colectivos y viajes.          |
| `pasajeros-service`  | 8082   | Generación y estado de pasajeros.                                    |
| `tramos-service`     | 8083   | Conexiones entre ciudades y tramos de viaje.                         |
| `api-gateway`        | 8080   | Puerta de entrada única (Spring Cloud Gateway) hacia los 3 servicios.|

Cada servicio es un proyecto Maven **independiente**, con su propia base de
datos (archivos JSON en su carpeta `data/`). Ningún servicio accede a los
datos de otro directamente: toda comunicación entre servicios ocurre vía
eventos de Kafka.

## Stack

- Java 17
- Spring Boot 3.3.4
- Spring Web (REST)
- Spring for Apache Kafka
- Spring Cloud Gateway 2023.0.3
- Lombok
- Persistencia propia en archivos JSON (Jackson), sin base de datos relacional

## Persistencia en JSON

Cada servicio guarda sus datos en `<servicio>/data/*.json` (uno por
entidad), a través de un `JsonRepository<T, ID>` genérico con operaciones
`findAll`, `findById`, `save` y `deleteById`. Los archivos ya existen
inicializados como `[]` y se actualizan en disco en cada escritura. Al
correr el servicio con `mvn spring-boot:run`, el directorio de trabajo es la
raíz del proyecto, por lo que la ruta relativa `./data` apunta a esa carpeta.

## Comunicación entre servicios (Kafka)

Requiere un broker de Kafka corriendo en `localhost:9092` (no incluido en
este repo). Tópicos usados:

| Tópico                       | Productor            | Consumidor(es)      | Propósito                                    |
|-------------------------------|-----------------------|----------------------|-----------------------------------------------|
| `colectivos.viajes.eventos`   | colectivos-service    | *(ninguno aún)*      | Salidas, llegadas y cambios de estado de viajes. |
| `pasajeros.eventos`           | pasajeros-service     | *(ninguno aún)*      | Generación y cambios de estado de pasajeros. |
| `tramos.solicitudes-viaje`    | pasajeros-service     | tramos-service        | Solicitud de resolución de ruta origen-destino. |
| `tramos.eventos`              | tramos-service        | pasajeros-service      | Tramos generados y cambios de estado.        |

Los listeners solo registran (log) el evento recibido: la lógica de
resolución de rutas, generación de pasajeros y reglas de negocio en general
queda fuera del alcance de este generador de base, a implementar por vos.

## Cómo compilar y levantar todo

Cada servicio se compila y ejecuta de forma independiente:

```bash
cd colectivos-service && mvn spring-boot:run
```

```bash
cd pasajeros-service && mvn spring-boot:run
```

```bash
cd tramos-service && mvn spring-boot:run
```

```bash
cd api-gateway && mvn spring-boot:run
```

Con los 4 procesos arriba, todo el tráfico puede pasar por el gateway en
`http://localhost:8080`, que rutea por prefijo de recurso:

- `/api/ciudades`, `/api/lineas`, `/api/paradas`, `/api/recorridos`,
  `/api/colectivos`, `/api/viajes` → `colectivos-service`
- `/api/pasajeros` → `pasajeros-service`
- `/api/conexiones`, `/api/tramos` → `tramos-service`

## Endpoints por servicio

Cada entidad expone CRUD estándar: `GET /api/<recurso>`,
`GET /api/<recurso>/{id}`, `POST /api/<recurso>`, `PUT /api/<recurso>/{id}`,
`DELETE /api/<recurso>/{id}`.

- **colectivos-service**: `/api/ciudades`, `/api/lineas`, `/api/paradas`,
  `/api/recorridos`, `/api/colectivos`, `/api/viajes`
  (`/api/viajes/{id}/estado` con `PATCH` además publica un evento de viaje).
- **pasajeros-service**: `/api/pasajeros`
  (el `POST` publica evento de pasajero generado + solicitud de viaje;
  `/api/pasajeros/{id}/estado` con `PATCH` publica evento de cambio de estado).
- **tramos-service**: `/api/conexiones`, `/api/tramos`
  (`/api/tramos/{id}/estado` con `PATCH` publica un evento de tramo).

## Pendiente (fuera de alcance de este generador)

- Lógica de negocio: generación automática de pasajeros, resolución de rutas,
  control de capacidad y movimiento de colectivos.
- Infraestructura de Kafka para desarrollo local (docker-compose).
- Autenticación/autorización en el gateway.
# transporte
