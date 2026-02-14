package com.capstone.productservice.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import jakarta.persistence.EntityListeners;

@Configuration
@EnableJpaAuditing
@EntityListeners(AuditingEntityListener.class)
public class JpaAuditingConfig {
}
