package ec.edu.espe.notificacionesservice.messaging;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String EXCHANGE = "publication.events";
    public static final String QUEUE_ACTIVITY = "notifications.activity";

    @Bean
    public TopicExchange publicationExchange() {
        return new TopicExchange(EXCHANGE, true, false);
    }

    @Bean
    public Queue notificationsQueue() {
        return QueueBuilder.durable(QUEUE_ACTIVITY).build();
    }

    // Bindings para user.* y publication.*
    @Bean
    public Binding bindingUser(Queue notificationsQueue, TopicExchange publicationExchange) {
        return BindingBuilder.bind(notificationsQueue).to(publicationExchange).with("user.*");
    }

    @Bean
    public Binding bindingPublication(Queue notificationsQueue, TopicExchange publicationExchange) {
        return BindingBuilder.bind(notificationsQueue).to(publicationExchange).with("publication.*");
    }
}
