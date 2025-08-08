package ec.edu.espe.gatewayservice.config.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

@Configuration
public class RequestLoggingFilter {

    private static final Logger log = LoggerFactory.getLogger(RequestLoggingFilter.class);

    @Bean
    public GlobalFilter simpleLogger() {
        return (exchange, chain) -> {
            var req = exchange.getRequest();
            log.info("REQ {} {}", req.getMethod(), req.getURI());
            return chain.filter(exchange).then(Mono.fromRunnable(() -> {
                var res = exchange.getResponse();
                log.info("RES status={}", res.getStatusCode());
            }));
        };
    }
}
