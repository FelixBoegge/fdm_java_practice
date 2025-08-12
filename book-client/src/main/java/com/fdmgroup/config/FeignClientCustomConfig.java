package com.fdmgroup.config;

import org.springframework.cloud.loadbalancer.core.ServiceInstanceListSupplier;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignClientCustomConfig {

	@Bean
	ServiceInstanceListSupplier discoveryClientServiceInstanceSupplier(ConfigurableApplicationContext ctx) {
		return ServiceInstanceListSupplier.builder()
				.withDiscoveryClient()
				.withSameInstancePreference()
				.build(ctx);
	}
}
