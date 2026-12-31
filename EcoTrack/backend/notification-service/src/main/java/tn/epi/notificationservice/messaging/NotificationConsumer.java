package tn.epi.notificationservice.messaging;
import org.springframework.amqp.rabbit.annotation.RabbitListener;import org.springframework.stereotype.Component;import org.springframework.mail.SimpleMailMessage;import org.springframework.mail.javamail.JavaMailSender;import org.springframework.beans.factory.annotation.Value;
@Component public class NotificationConsumer{
private final JavaMailSender sender;@Value("${ecotrack.notification.to}") private String recipient;
public NotificationConsumer(JavaMailSender s){sender=s;}
@RabbitListener(queues="collection.notification.queue") public void receive(Event e){SimpleMailMessage m=new SimpleMailMessage();m.setTo(recipient);m.setSubject("EcoTrack - demande de collecte");m.setText("Demande #"+e.collectionId()+" créée au point "+e.collectionPoint()+", quantité estimée "+e.estimatedKg()+" kg.");sender.send(m);}
public record Event(Long collectionId,Long wasteTypeId,String collectionPoint,Double estimatedKg){}
}