package ec.edu.espe.notificacionesservice.messaging;

import ec.edu.espe.notificacionesservice.service.NotificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class ActivityListener {
    private static final Logger log = LoggerFactory.getLogger(ActivityListener.class);

    private final NotificationService service;

    public ActivityListener(NotificationService service) {
        this.service = service;
    }

    @RabbitListener(queues = RabbitConfig.QUEUE_ACTIVITY)
    public void onActivity(@Payload Map<String, Object> payload) {
        log.info("Evento recibido en notificaciones: {}", payload);
        // Guardar notificación genérica
        String type = (String) payload.getOrDefault("type", "event");
        String message = payload.toString();
        String user = (String) payload.getOrDefault("email", (String) payload.getOrDefault("user", "anon"));
        service.create(type, message, user);
    }
}
