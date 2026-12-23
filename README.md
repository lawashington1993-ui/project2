# MediLabo Solutions

MediLabo Solutions is a microservices application for managing patient information,
physician observations, and type 2 diabetes risk assessments.

## Architecture

- `gateway-service`: Spring Cloud Gateway entry point on port 8080.
- `patient-service`: SQL patient records on port 8081.
- `notes-service`: MongoDB physician notes on port 8082.
- `risk-service`: diabetes risk assessment on port 8083.
- `frontend-service`: independent Spring MVC/Thymeleaf UI on port 8084.
- `docker-compose.yml`: local deployment of the application and databases.

## Run with Docker and MongoDB Atlas

MongoDB is hosted in MongoDB Atlas rather than in a Docker container.

1. Create a database user in Atlas.
2. Add the computer or deployment IP address to Atlas Network Access.
3. Copy `.env.example` to `.env`.
4. Replace the placeholders in `MONGODB_URI` with the Atlas cluster host,
   database username, and database password.
5. Build and start the application:

```bash
docker compose up --build
```

Do not commit `.env` or the real Atlas password.

Open `http://localhost:8084`. Authentication is Basic:

- coordinator / password
- physician / password

The gateway is available at `http://localhost:8080`.

## Run locally

Use JDK 21 or JDK 17 and Maven:

```bash
mvn clean package
```

Set `MONGODB_URI` before starting the notes service:

```powershell
$env:MONGODB_URI="mongodb+srv://<database-user>:<password>@<cluster-host>/medilabo?retryWrites=true&w=majority"
java -jar notes-service\target\notes-service-1.0.0-SNAPSHOT.jar
```

Start the other services separately, then open the frontend.

Platform versions are managed centrally by the root Maven build: Spring Boot
3.3.5 and Spring Cloud 2023.0.3.

## API

Patient aliases are provided for both REST conventions:

- `GET /patients` or `GET /patient`
- `GET /patients/{id}` or `GET /patient/{id}`
- `POST /patients` or `POST /patient/add`
- `PUT /patients/{id}` or `PUT /patient/update/{id}`
- `DELETE /patients/{id}`

Notes:

- `GET /patHistory/{patientId}`
- `POST /patHistory/add`
- `GET /notes/patient/{patientId}` (REST alias)
- `POST /notes` (REST alias)

Risk:

- `GET /assess/{patientId}`
- `GET /risk/patient/{patientId}` (REST alias)

## Databases

Patient data is stored in MySQL (H2 for local tests). The patient schema contains
one normalized table; address and phone are nullable. Physician notes use MongoDB
because notes are document-oriented and evolve independently from patient records.
The MongoDB URI is supplied through `MONGODB_URI`; the credentials are not
stored in Java, Docker Compose, or the repository. Atlas data is stored in the
`medilabo` database and the `patient_notes` collection.

The notes service loads the official nine-note test fixture when the collection
is empty. To replace notes belonging only to test patient IDs 1-4 in an existing
Atlas collection, explicitly run the one-time seeder:

```powershell
docker compose run --rm --no-deps --entrypoint java notes-service -jar /app/app.jar --spring.main.web-application-type=none --seed-official-test-data=true
```

This replaces notes for the four synthetic test patients and leaves notes for
other patient IDs untouched.

## Green Code recommendations

1. **Measure first:** Use application metrics and cloud cost/carbon dashboards to
   establish CPU, memory, network, and emissions baselines before optimization.
2. **Scale services independently:** Keep microservices small and autoscale only
   services with demonstrated load; stop unused local containers and idle environments.
3. **Return only needed data:** Use DTO projections and pagination, avoiding full
   patient or notes payloads where the UI requires only summary fields.
4. **Use caching carefully:** Cache immutable or rarely changing reference data
   with bounded TTLs, and never cache restricted records unnecessarily.
5. **Avoid wasteful polling:** Prefer one assessment request per patient view and
   server-side filtering over repeatedly fetching all patients and notes.
6. **Keep algorithms lean:** Count trigger terms once, in the smallest required
   scope, and avoid repeated network calls or redundant document scans.
7. **Optimize build and image assets:** Use multi-stage Docker builds, pinned slim
   base images, and `.dockerignore` to reduce build time and transferred/hosted data.
8. **Automate lifecycle cleanup:** Shut down review environments, remove old images,
   archive obsolete logs, and schedule backup retention to reduce storage growth.
9. **Choose efficient infrastructure:** Prefer renewable-energy regions and
   right-sized instances; compare provider carbon data alongside latency and cost.
10. **Improve developer discipline:** Lean refactoring, quality checks, and early
    error detection reduce rework, test runs, storage, and deployment waste.

These recommendations are documentation for future implementation; they are not
presented as implemented performance guarantees.
