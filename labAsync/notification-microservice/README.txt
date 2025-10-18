Proyecto: Sistema de Gestión de Anteproyectos - Microservicios

Este proyecto está compuesto por dos microservicios que trabajan en conjunto mediante mensajería asíncrona (RabbitMQ) para registrar anteproyectos y notificar a los interesados.

1. Microservicio de Envío (submission-microservice)
   - Puerto: 8080
   - Funcionalidad: Registra anteproyectos y publica mensajes en RabbitMQ.
   - Endpoints REST:
        POST /api/submission/anteproyecto   → Registrar un nuevo anteproyecto
        GET  /api/submission/anteproyecto/{id} → Obtener un anteproyecto por ID
   - Base de datos: H2 en memoria (nombre: submissiondb)
   - Documentación API: http://localhost:8080/swagger-ui.html

2. Microservicio de Notificaciones (notification-microservice)
   - Puerto: 8081
   - Funcionalidad: Consume mensajes de la cola "anteproyecto.submitted" y simula el envío de correos electrónicos.
   - No expone endpoints HTTP (solo consume mensajes).
   - Base de datos: H2 en memoria (nombre: notificationdb)

Requisitos previos:
- Java 17 o superior
- Apache Maven
- RabbitMQ ejecutándose en localhost:5672 con credenciales por defecto (guest/guest)
  (Se recomienda usar Docker: docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:3-management)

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
   - Notificaciones: No tiene API REST (solo consume mensajes)

Formato del mensaje en RabbitMQ (cola: anteproyecto.submitted):
{
  "idAnteproyecto": "AP-2024-001",
  "titulo": "Sistema de Gestión Académica",
  "jefeDepartamentoEmail": "jefe@unicauca.edu.co",
  "estudianteEmail": "estudiante@unicauca.edu.co",
  "tutor1Email": "tutor1@unicauca.edu.co",
  "tutor2Email": "tutor2@unicauca.edu.co"
}

Notas:
- El flujo principal comienza al registrar un anteproyecto en el microservicio de envío. Esto desencadena automáticamente la publicación de un mensaje en RabbitMQ, que es consumido por el microservicio de notificaciones.
- En un entorno de producción, se debe reemplazar H2 por una base de datos persistente y ajustar las credenciales de RabbitMQ.

