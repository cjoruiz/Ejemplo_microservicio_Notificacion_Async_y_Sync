#  Microservicios de Gestión de Anteproyectos Académicos

Este repositorio contiene dos microservicios independientes que trabajan en conjunto para gestionar el registro y notificación de anteproyectos académicos en la Universidad de Cauca.

---

##  Microservicios incluidos

1. **Submission Microservice** (`submission-microservice`)  
   - Responsable del **registro y consulta** de anteproyectos.
   - Persiste los datos en una base de datos.
   - Notifica al servicio de notificaciones tras registrar un anteproyecto.

2. **Notification Microservice** (`notification-microservice`)  
   - Responsable del **envío de notificaciones** (simuladas por consola) a los actores involucrados:
     - Estudiante
     - Jefe de Departamento
     - Tutor(es)
   - Recibe solicitudes síncronas desde el microservicio de Submission.

---

##  Tecnologías utilizadas

- **Java 17+**
- **Spring Boot 3.x**
- **Spring Web MVC**
- **Spring Data JPA** (con H2 en memoria para desarrollo)
- **Lombok**
- **OpenFeign** (comunicación entre microservicios)
- **SpringDoc OpenAPI** (documentación automática con Swagger UI)
- **Maven**

---

##  Endpoints disponibles

###  Submission Microservice (`http://localhost:8080`)

| Método | Endpoint                     | Descripción                             |
|--------|------------------------------|-----------------------------------------|
| POST   | `/api/submission/anteproyecto` | Registra un nuevo anteproyecto          |
| GET    | `/api/submission/anteproyecto/{id}` | Obtiene un anteproyecto por su ID     |

###  Notification Microservice (`http://localhost:8081`)

| Método | Endpoint                          | Descripción                             |
|--------|-----------------------------------|-----------------------------------------|
| POST   | `/api/notificaciones/anteproyecto` | Recibe datos y simula envío de correos |

>  El microservicio de Submission llama automáticamente al de Notification al registrar un anteproyecto.

---

##  Documentación OpenAPI (Swagger UI)

Una vez iniciados los microservicios, accede a:

- **Submission Microservice**:  
  http://localhost:8080/swagger-ui.html

- **Notification Microservice**:  
  http://localhost:8081/swagger-ui.html

También puedes ver el JSON OpenAPI en:
- http://localhost:8080/v3/api-docs
- http://localhost:8081/v3/api-docs

---

## ▶ Cómo ejecutar

### Requisitos
- JDK 17 o superior
- Maven
- (Opcional) IDE como IntelliJ IDEA o VS Code

### Pasos

1. **Iniciar el Notification Microservice** (puerto 8081):
   ```bash
   cd notification-microservice
   mvn spring-boot:run