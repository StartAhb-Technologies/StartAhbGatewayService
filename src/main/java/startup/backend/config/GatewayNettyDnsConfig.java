package startup.backend.config;

import io.netty.resolver.DefaultAddressResolverGroup;
import org.springframework.cloud.gateway.config.HttpClientCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configures Reactor Netty to use JVM/OS address resolution so Windows local
 * Eureka hostnames (such as *.mshome.net) resolve without failing Netty DNS lookup.
 */
@Configuration
public class GatewayNettyDnsConfig {

    @Bean
    public HttpClientCustomizer jvmDnsResolverCustomizer() {
        return httpClient -> httpClient.resolver(DefaultAddressResolverGroup.INSTANCE);
    }
}
