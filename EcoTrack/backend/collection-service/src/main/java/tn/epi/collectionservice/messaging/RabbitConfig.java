package tn.epi.collectionservice.messaging;
import org.springframework.amqp.core.*;import org.springframework.context.annotation.*;
@Configuration public class RabbitConfig{
@Bean TopicExchange exchange(){return new TopicExchange("ecotrack.exchange");}
@Bean Queue queue(){return QueueBuilder.durable("collection.notification.queue").build();}
@Bean Binding binding(Queue queue,TopicExchange exchange){return BindingBuilder.bind(queue).to(exchange).with("collection.created");}
}