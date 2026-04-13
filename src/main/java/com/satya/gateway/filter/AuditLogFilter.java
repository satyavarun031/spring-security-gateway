package com.satya.gateway.filter;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import java.time.Instant;

/**
 * PCI-DSS aligned audit logger.
 * Logs every request/response — sanitized (no PAN, no secrets in logs).
 *
 * @author Satya Varun Bandi
 */
@Slf4j
@Component
public class AuditLogFilter implements GlobalFilter, Ordered {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        long start = System.currentTimeMillis();
        String requestId = java.util.UUID.randomUUID().toString();
        String user = exchange.getRequest().getHeaders().getFirst("X-Auth-User");
        String method = exchange.getRequest().getMethod().name();
        String path   = exchange.getRequest().getURI().getPath();
        String ip     = getClientIp(exchange);

        exchange.getAttributes().put("requestId", requestId);

        return chain.filter(exchange).doFinally(signal -> {
            long elapsed = System.currentTimeMillis() - start;
            int status = exchange.getResponse().getStatusCode() != null
                    ? exchange.getResponse().getStatusCode().value() : 0;

            // Structured audit log — PCI-DSS requires logging who/what/when/result
            log.info("[AUDIT] requestId={} ts={} method={} path={} status={} duration={}ms user={} ip={}",
                    requestId, Instant.now(), method, path, status, elapsed,
                    user != null ? user : "anonymous", ip);
        });
    }

    private String getClientIp(ServerWebExchange exchange) {
        String forwarded = exchange.getRequest().getHeaders().getFirst("X-Forwarded-For");
        if (forwarded != null) return forwarded.split(",")[0].trim();
        var addr = exchange.getRequest().getRemoteAddress();
        return addr != null ? addr.getAddress().getHostAddress() : "unknown";
    }

    @Override
    public int getOrder() { return -80; }
}
