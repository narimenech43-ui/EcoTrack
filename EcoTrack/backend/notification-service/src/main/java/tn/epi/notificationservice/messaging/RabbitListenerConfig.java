package tn.epi.notificationservice.messaging;
import org.springframework.amqp.core.*;import org.springframework.context.annotation.*;
@Configuration public class RabbitListenerConfig{
@Bean TopicExchange exchange(){return new TopicExchange("ecotrack.exchange");}
@Bean Queue queue(){return QueueBuilder.durable("collection.notification.queue").build();}
@Bean Binding binding(Queue q,TopicExchange e){return BindingBuilder.bind(q).to(e).with("collection.created");}
}