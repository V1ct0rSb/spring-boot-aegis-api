package com.v1ct0rsb.aegis_rabbitmq.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import com.v1ct0rsb.aegis_rabbitmq.entity.EmailModel;


public interface EmailRepository extends JpaRepository<EmailModel, UUID> {
}
