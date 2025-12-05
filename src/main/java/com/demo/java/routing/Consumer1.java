package com.demo.java.routing;

import java.io.IOException;

import com.rabbitmq.client.AMQP;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.Consumer;
import com.rabbitmq.client.DefaultConsumer;
import com.rabbitmq.client.Envelope;

public class Consumer1 {
    static void main() throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();
        String exchangeName = "test_direct";
        String queueName = "error_queue";

        // Ensure the exchange exists (idempotent)
        channel.exchangeDeclare(exchangeName, com.rabbitmq.client.BuiltinExchangeType.DIRECT, true, false, false, null);

        // Declare and bind this consumer-owned queue
        channel.queueDeclare(queueName, true, false, false, null);
        channel.queueBind(queueName, exchangeName, "error");
        Consumer consumer = new DefaultConsumer(channel) {
            @Override
            public void handleDelivery(String consumerTag, Envelope envelope, AMQP.BasicProperties properties, byte[] body) throws IOException {
                System.out.println("Consumer1 Received message:  " + new String(body));
            }
        };
        channel.basicConsume(queueName, true, consumer);
    }
}
