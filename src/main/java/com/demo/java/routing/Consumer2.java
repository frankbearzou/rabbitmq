package com.demo.java.routing;

import java.io.IOException;

import com.rabbitmq.client.AMQP;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.Consumer;
import com.rabbitmq.client.DefaultConsumer;
import com.rabbitmq.client.Envelope;

public class Consumer2 {
    static void main() throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();
        String exchangeName = "test_direct";
        String errorQueue = "error_queue";
        String warningQueue = "warning_queue";
        String infoQueue = "info_queue";

        // Ensure the exchange exists (idempotent)
        channel.exchangeDeclare(exchangeName, com.rabbitmq.client.BuiltinExchangeType.DIRECT, true, false, false, null);

        // Declare and bind queues owned by this consumer
        channel.queueDeclare(errorQueue, true, false, false, null);
        channel.queueBind(errorQueue, exchangeName, "error");

        channel.queueDeclare(warningQueue, true, false, false, null);
        channel.queueBind(warningQueue, exchangeName, "warning");

        channel.queueDeclare(infoQueue, true, false, false, null);
        channel.queueBind(infoQueue, exchangeName, "info");
        Consumer consumer = new DefaultConsumer(channel) {
            @Override
            public void handleDelivery(String consumerTag, Envelope envelope, AMQP.BasicProperties properties, byte[] body) throws IOException {
                System.out.println("Consumer2 Received message:  " + new String(body));
            }
        };
        channel.basicConsume(errorQueue, true, consumer);
        channel.basicConsume(warningQueue, true, consumer);
        channel.basicConsume(infoQueue, true, consumer);
    }
}
