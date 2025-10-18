Proyecto: Sistema de Gestión de Anteproyectos - Microservicios

Este proyecto está compuesto por dos microservicios independientes que trabajan en conjunto para gestionar el registro de anteproyectos y el envío de notificaciones por correo electrónico mediante mensajería asíncrona.

1. Microservicio de Envío (submission-microservice)
   - Puerto: 8080
   - Funcionalidad: Permite registrar anteproyectos y consultarlos por ID.
   - Al registrar un anteproyecto, publica un mensaje en una cola de RabbitMQ para que sea procesado por el microservicio de notificaciones.
   - Endpoints:
        POST /api/submission/anteproyecto   → Registrar un nuevo anteproyecto
        GET  /api/submission/anteproyecto/{id} → Obtener un anteproyecto por ID
   - Base de datos: H2 en memoria (nombre: submissiondb)
   - Documentación API: Disponible en http://localhost:8080/swagger-ui.html

2. Microservicio de Notificaciones (notification-microservice)
   - Puerto: 8081
   - Funcionalidad: Escucha mensajes de la cola de RabbitMQ y simula el envío de correos electrónicos a los destinatarios (jefe de departamento, estudiante, tutores).
   - También expone un endpoint REST para pruebas manuales de notificación.
   - Endpoints:
        POST /api/notificaciones/anteproyecto → Enviar notificación manualmente (para pruebas)
   - Base de datos: H2 en memoria (nombre: notificationdb)
   - Documentación API: Disponible en http://localhost:8081/swagger-ui.html

Requisitos previos:
- Java 17 o superior
- Apache Maven
- RabbitMQ ejecutándose en localhost:5672 con credenciales por defecto (guest/guest)
  (Se recomienda usar Docker: docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:3-management)

Configuración:
- Ambos microservicios usan bases de datos H2 en memoria, por lo que los datos se pierden al reiniciar la aplicación.
- La configuración de RabbitMQ es idéntica en ambos servicios y apunta al mismo host y cola: "anteproyecto.submitted".
- Se ha incluido soporte para Swagger UI mediante la dependencia springdoc-openapi-starter-webmvc-ui.

Instrucciones para ejecutar:

1. Iniciar RabbitMQ (si no está activo):
   docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:3-management

2. Compilar y ejecutar el microservicio de envío:
   cd submission-microservice
   mvn spring-boot:run

3. Compilar y ejecutar el microservicio de notificaciones:
   cd notification-microservice
   mvn spring-boot:run

4. Acceder a la documentación:
   - Envío: http://localhost:8080/swagger-ui.html
   - Notificaciones: http://localhost:8081/swagger-ui.html

5. (Opcional) Acceder a las consolas H2:
   - Envío: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:submissiondb)
   - Notificaciones: http://localhost:8081/h2-console (JDBC URL: jdbc:h2:mem:notificationdb)

Notas:
- El flujo principal comienza al registrar un anteproyecto en el microservicio de envío. Esto desencadena automáticamente la publicación de un mensaje en RabbitMQ, que es consumido por el microservicio de notificaciones.
- El endpoint POST en /api/notificaciones/anteproyecto del microservicio de notificaciones está destinado únicamente a pruebas manuales y no forma parte del flujo normal del sistema.
- En un entorno de producción, se debe reemplazar H2 por una base de datos persistente (como PostgreSQL o MySQL) y ajustar las credenciales de RabbitMQ.

Dependencias clave:
- Spring Boot 3.x
- Spring Web, Spring Data JPA, Spring AMQP
- H2 Database (solo para desarrollo)
- Lombok
- springdoc-openapi-starter-webmvc-ui (para documentación Swagger)

Autores:
Universidad del Cauca - Facultad de Ingeniería Electrónica y Telecomunicaciones
Proyecto académico - Arquitectura de Microservicios