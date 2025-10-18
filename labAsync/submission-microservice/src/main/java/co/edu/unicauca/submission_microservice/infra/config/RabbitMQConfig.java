package co.edu.unicauca.submission_microservice.infra.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de RabbitMQ para el microservicio de envío de anteproyectos.
 * Define la cola de mensajes y el template para serializar objetos Java a JSON.
 * 
 * <p>El nombre de la cola debe coincidir exactamente con el usado por el
 * microservicio de notificaciones para garantizar la interoperabilidad.</p>
 */
@Configuration
public class RabbitMQConfig {

    /**
     * Nombre de la cola compartida entre microservicios.
     * Este valor debe ser idéntico en ambos microservicios (envío y notificaciones).
     */
    public static final String ANTEPROYECTO_QUEUE = "anteproyecto.submitted";

    /**
     * Declara la cola de mensajes para anteproyectos.
     * La cola es duradera (durable = true) para que persista entre reinicios de RabbitMQ.
     *
     * @return objeto Queue configurado con el nombre compartido
     */
    @Bean
    public Queue anteproyectoQueue() {
        return new Queue(ANTEPROYECTO_QUEUE, true);
    }

    /**
     * Configura el RabbitTemplate para publicar mensajes en formato JSON.
     * Utiliza Jackson para convertir objetos Java a JSON y viceversa.
     *
     * @param connectionFactory conexión a RabbitMQ gestionada por Spring
     * @return RabbitTemplate listo para enviar mensajes JSON
     */
    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(jsonMessageConverter());
        return rabbitTemplate;
    }

    /**
     * Conversor de mensajes basado en Jackson para serialización/deserialización JSON.
     *
     * @return conversor configurado para trabajar con objetos Java
     */
    @Bean
    public Jackson2JsonMessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}