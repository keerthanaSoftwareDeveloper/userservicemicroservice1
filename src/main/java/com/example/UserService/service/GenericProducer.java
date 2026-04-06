package com.example.UserService.service;

import com.example.UserService.dto.Payment;
import com.example.UserService.dto.UserEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class GenericProducer {
//
//    private final KafkaTemplate<String, UserEvent> orderKafkaTemplate;
//    private final KafkaTemplate<String, Payment> paymentKafkaTemplate;
//
//
//    public GenericProducer(@Qualifier("orderKafkaTemplate") KafkaTemplate<String, UserEvent> orderKafkaTemplate,
//                           @Qualifier("paymentKafkaTemplate") KafkaTemplate<String, Payment> paymentKafkaTemplate) {
//
//        this.orderKafkaTemplate = orderKafkaTemplate;
//        this.paymentKafkaTemplate = paymentKafkaTemplate;
//    }

@Autowired
private KafkaTemplate<String, UserEvent> orderKafkaTemplate;

@Autowired
private KafkaTemplate<String, Payment> paymentKafkaTemplate;

    // Send a POJO
    public void sendUserEvent(UserEvent userEvent) {
        orderKafkaTemplate.send("user-register-topic", userEvent);
        System.out.println("Sent UserEvent: " + userEvent);
    }

    // Send another POJOcmd

    public void sendPayment(Payment payment) {
        paymentKafkaTemplate.send("payment-topic", payment);
        System.out.println("Sent Payment: " + payment);
    }

//     Send a String message
//    public void sendString(String topic, String message) {
//        orderKafkaTemplate.send(topic, message);
//        System.out.println("Sent String message: " + message);
//    }

    // Send a generic Object
//    public void sendObject(String topic, Object obj) {
//        orderKafkaTemplate.send(topic, obj);
//        System.out.println("Sent Object: " + obj);
//    }
}
