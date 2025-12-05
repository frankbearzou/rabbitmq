package com.demo.java.routing.logs;

import com.rabbitmq.client.BuiltinExchangeType;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

public class Consumer1 {
    public static void main(String[] args) throws Exception {
        String exchangeName = "logs";

        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();
        channel.exchangeDeclare(exchangeName, BuiltinExchangeType.DIRECT);

        String queueName = channel.queueDeclare().getQueue();
        channel.queueBind(queueName, exchangeName, "error");
        channel.queueBind(queueName, exchangeName, "warning");
        channel.queueBind(queueName, exchangeName, "info");

        channel.basicConsume(queueName, true, (consumerTag, delivery) -> {
            System.out.println("consumerTag=" + consumerTag + ", key: " + delivery.getEnvelope().getRoutingKey() + ", message=" + new String(delivery.getBody()));
        }, tag->{});
    }
}
