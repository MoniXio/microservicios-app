package ec.edu.espe.catalogoservice.messaging;

import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    public static final String EXCHANGE = "publication.events";

    @Bean
    public TopicExchange publicationExchange() {
        return new TopicExchange(EXCHANGE, true, false);
    }
}
