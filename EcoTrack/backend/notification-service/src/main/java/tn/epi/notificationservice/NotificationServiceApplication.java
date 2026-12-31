package tn.epi.notificationservice;
import org.springframework.boot.SpringApplication;import org.springframework.boot.autoconfigure.SpringBootApplication;import org.springframework.amqp.rabbit.annotation.EnableRabbit;
@SpringBootApplication @EnableRabbit public class NotificationServiceApplication{public static void main(String[]a){SpringApplication.run(NotificationServiceApplication.class,a);}}
