package com.demo.java.routing.logs;

import com.rabbitmq.client.BuiltinExchangeType;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

public class Producer {

    static void main() throws Exception {
        String exchangeName = "logs";

        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();
        channel.exchangeDeclare(exchangeName, BuiltinExchangeType.DIRECT);
        channel.basicPublish(exchangeName, "info", null, ("Hello World!").getBytes());
        channel.close();
        connection.close();
    }
}
