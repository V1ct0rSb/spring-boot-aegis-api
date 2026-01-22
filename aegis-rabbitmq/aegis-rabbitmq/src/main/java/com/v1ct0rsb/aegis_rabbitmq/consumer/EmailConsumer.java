package com.v1ct0rsb.aegis_rabbitmq.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import com.v1ct0rsb.aegis_rabbitmq.dto.EmailDTO;
import com.v1ct0rsb.aegis_rabbitmq.entity.EmailModel;
import com.v1ct0rsb.aegis_rabbitmq.service.EmailService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class EmailConsumer {

    private final EmailService emailService;

    @RabbitListener(queues = "${broker.queue.email.name}")
    public void listenEmailQueue(EmailDTO emailDTO) {
        var emailModel = new EmailModel();
        BeanUtils.copyProperties(emailDTO, emailModel);
        emailModel.setUserId(emailDTO.id());
        emailModel.setEmailTo(emailDTO.email());
        emailModel.setSubject(emailDTO.titulo());
        emailModel.setText(emailDTO.texto());

        emailService.sendEmail(emailModel);
        System.out.println("Email processado para: " + emailDTO.email());
    }
}