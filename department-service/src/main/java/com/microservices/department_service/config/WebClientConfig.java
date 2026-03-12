package com.microservices.department_service.config;

import com.microservices.department_service.client.EmployeeClient;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class WebClientConfig {

    @Bean
    @LoadBalanced
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }

    @Bean
    public WebClient employeeWebClient(WebClient.Builder builder) {
        return builder
                .baseUrl("http://employee-service")
                .build();
    }

    @Bean
    public EmployeeClient employeeClient(WebClient employeeWebClient) {

        HttpServiceProxyFactory factory =
                HttpServiceProxyFactory
                        .builderFor(WebClientAdapter.create(employeeWebClient))
                        .build();

        return factory.createClient(EmployeeClient.class);
    }
}