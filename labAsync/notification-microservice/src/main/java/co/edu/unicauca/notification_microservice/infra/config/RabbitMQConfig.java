package co.edu.unicauca.notification_microservice.infra.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de RabbitMQ para el microservicio de notificaciones.
 * Define la cola de consumo y el template para convertir mensajes JSON.
 */
@Configuration
public class RabbitMQConfig {

    /**
     * Nombre de la cola que este microservicio escucha.
     * Debe coincidir exactamente con el nombre usado por el microservicio de envío.
     */
    public static final String ANTEPROYECTO_QUEUE = "anteproyecto.submitted";

    /**
     * Declara la cola de mensajes para anteproyectos.
     * La cola es duradera (persiste entre reinicios).
     *
     * @return objeto Queue configurado
     */
    @Bean
    public Queue anteproyectoQueue() {
        return new Queue(ANTEPROYECTO_QUEUE, true);
    }

    /**
     * Configura el RabbitTemplate para enviar y recibir mensajes JSON.
     *
     * @param connectionFactory conexión a RabbitMQ
     * @return RabbitTemplate con conversor JSON
     */
    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(jsonMessageConverter());
        return rabbitTemplate;
    }

    /**
     * Conversor de mensajes JSON para serializar/deserializar objetos Java.
     *
     * @return Jackson2JsonMessageConverter
     */
    @Bean
    public Jackson2JsonMessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}