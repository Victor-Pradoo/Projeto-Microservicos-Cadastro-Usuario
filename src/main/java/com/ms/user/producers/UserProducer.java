package com.ms.user.producers;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.ms.user.Models.UserModel;
import com.ms.user.dtos.EmailDto;

@Component
public class UserProducer {

    final RabbitTemplate rabbitTemplate;

    public UserProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Value("${broker.queue.email.name}")
    private String routingkey;


    public void publishMessageEmail(UserModel userModel){
        var emailDto = new EmailDto();
        emailDto.setUserId(userModel.getUserID());
        emailDto.setEmailTo(userModel.getEmail());
        emailDto.setSubject("Cadastro realizado com sucesso");
        emailDto.setText(userModel.getName() + "\nSeja bem vindo(a)! \nAgradeçemos o seu cadastro no nosso portal!");

        //Como estamos utilizando o Deafault Exchange, para conseguirmos enviar nossa mensagem precisamos preecher o método abaixo neste padrão
        //exchange="", routingkey=<nome-da-fila>, <conteúdo>
        rabbitTemplate.convertAndSend("", routingkey, emailDto);
    }
}
