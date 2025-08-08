package ec.edu.espe.publicacionesservice.messaging;

import com.fasterxml.jackson.databind.ObjectMapper;
import ec.edu.espe.publicacionesservice.domain.OutboxEvent;
import ec.edu.espe.publicacionesservice.repo.OutboxEventRepository;
import org.slf4j.Logger; import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@EnableScheduling
public class OutboxJob {
    private static final Logger log = LoggerFactory.getLogger(OutboxJob.class);

    private final OutboxEventRepository repo;
    private final RabbitTemplate rabbit;
    private final ObjectMapper mapper = new ObjectMapper();

    public OutboxJob(OutboxEventRepository repo, RabbitTemplate rabbit) {
        this.repo = repo;
        this.rabbit = rabbit;
    }

    // Corre cada 2s; publica eventos PENDIENTE y marca ENVIADO
    @Scheduled(fixedDelay = 2000)
    public void publishPending() {
        List<OutboxEvent> pend = repo.findByEstado("PENDIENTE");
        for (OutboxEvent e : pend) {
            try {
                // routingKey = eventType mapeada a topic (ya viene como publication.submitted, etc.)
                rabbit.convertAndSend(RabbitConfig.EXCHANGE, e.getEventType(), mapper.readTree(e.getPayloadJson()));
                e.setEstado("ENVIADO");
                repo.save(e);
                log.info("Outbox ENVIADO: {}", e.getEventType());
            } catch (Exception ex) {
                log.error("Outbox ERROR {}", e.getId(), ex);
                e.setEstado("ERROR");
                repo.save(e);
            }
        }
    }
}
