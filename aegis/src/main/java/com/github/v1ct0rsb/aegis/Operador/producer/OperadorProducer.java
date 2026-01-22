package com.github.v1ct0rsb.aegis.Operador.producer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import com.github.v1ct0rsb.aegis.Incidente.entity.IncidenteModel;
import com.github.v1ct0rsb.aegis.Operador.entity.EmailRabbitModel;
import com.github.v1ct0rsb.aegis.Operador.entity.OperadorModel;

@Component
public class OperadorProducer {
    private final RabbitTemplate rabbitTemplate;

    @Value("${broker.queue.email.name}")
    private String emailRoutingKey;

    public OperadorProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    // Email de boas-vindas para operador
    public void publishMessageEmail(OperadorModel operador) {
        try {
            var emailRabbit = new EmailRabbitModel();
            emailRabbit.setId(operador.getId());
            emailRabbit.setEmail(operador.getEmail());
            emailRabbit.setTitulo("Bem-vindo à Plataforma Aegis!");
            emailRabbit.setTexto(operador.getNome() +
                                     ", seja bem-vindo!\nAgradecemos o seu cadastro para utilizar da nossa plataforma!");

            rabbitTemplate.convertAndSend("", emailRoutingKey, emailRabbit);
            System.out.println("Email de cadastro enviado para fila: " + operador.getEmail());
        } catch (Exception e) {
            System.err.println("Erro ao enviar notificação de email: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Email de novo incidente atribuído ao operador
    public void publishIncidenteEmail(IncidenteModel incidente) {
        try {
            var operador = incidente.getOperadorResponsavel();
            var cliente = incidente.getCliente();

            var emailRabbit = new EmailRabbitModel();
            emailRabbit.setId(incidente.getId());
            emailRabbit.setEmail(operador.getEmail());
            emailRabbit.setTitulo("Novo Incidente: " + incidente.getCategoria());

            String texto = String.format("""
            Olá %s,
            
            Um novo incidente foi atribuído a você:
            
            Categoria: %s
            Status: %s
            Descrição: %s
            
            Localização:
            %s - CEP: %s
            
            Cliente: %s
            Contato: %s
            
            Atenciosamente,
            Sistema Aegis
            """,
                                         operador.getNome(),
                                         incidente.getCategoria(),
                                         incidente.getStatus(),
                                         incidente.getDescricao(),
                                         incidente.getEndereco(),
                                         incidente.getCep(),
                                         cliente.getNome(),
                                         cliente.getTelefone()
            );

            emailRabbit.setTexto(texto);

            rabbitTemplate.convertAndSend("", emailRoutingKey, emailRabbit);
            System.out.println("Email de incidente enviado para: " + operador.getEmail());
        } catch (Exception e) {
            System.err.println("Erro ao enviar email de incidente: " + e.getMessage());
            e.printStackTrace();
        }
    }
}