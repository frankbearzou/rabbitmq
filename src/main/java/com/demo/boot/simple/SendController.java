package com.demo.boot.simple;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SendController {

    private RabbitTemplate rabbitTemplate;

    public SendController(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @GetMapping("/simple")
    public String send(@RequestParam String message) {
        rabbitTemplate.convertAndSend("simple_exchange", "123", message);
        return message;
    }


}
