package ec.edu.espe.catalogoservice.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class PublicationEventListener {
    private static final Logger log = LoggerFactory.getLogger(PublicationEventListener.class);

    // Escucha todos los eventos de publication.* (ajustaremos a 'publication.published' luego)
    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(value = "catalog.publications", durable = "true"),
            exchange = @Exchange(value = RabbitConfig.EXCHANGE, type = "topic"),
            key = "publication.*"
    ))
    public void onEvent(@Payload Map<String, Object> payload) {
        log.info("Evento recibido en catálogo: {}", payload);
        // TODO: mapear payload -> CatalogItem y guardar/actualizar
    }
}
