package com.demo.boot.simple;

import java.io.IOException;

import com.rabbitmq.client.Channel;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class ReceiverService {

    @RabbitListener(bindings = @QueueBinding(exchange = @Exchange(value = "simple_exchange"), value = @Queue(value = "simple_queue")))
    public void receiveMessage(String messageData, Channel channel, Message message) {
        try {
            System.out.println(messageData);
            channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
        } catch (Exception e) {
            e.printStackTrace();
            try {
                Boolean redelivered = message.getMessageProperties().getRedelivered();
                System.out.println(redelivered);
                if (Boolean.TRUE.equals(redelivered)) {
                    channel.basicNack(message.getMessageProperties().getDeliveryTag(), false, false);
                }  else {
                    channel.basicNack(message.getMessageProperties().getDeliveryTag(), false, true);
                }
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }
    }
}
