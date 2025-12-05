package com.demo.java.fanout;

import com.rabbitmq.client.BuiltinExchangeType;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

public class Producer {
    static void main() throws Exception {
        String exchangeName = "fanout_exchange";

        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        channel.exchangeDeclare(exchangeName, BuiltinExchangeType.FANOUT);

        channel.basicPublish(exchangeName, "", null, "Hello World".getBytes());

        channel.close();
        connection.close();
    }
}
