package tn.epi.collectionservice.api;
import java.util.*;import org.springframework.web.bind.annotation.*;import org.springframework.http.*;import org.springframework.amqp.rabbit.core.RabbitTemplate;import jakarta.validation.Valid;
import tn.epi.collectionservice.domain.CollectionRequest;import tn.epi.collectionservice.repo.CollectionRepository;import tn.epi.collectionservice.client.WasteClient;import tn.epi.collectionservice.api.dto.CollectionDtos.*;
@RestController @RequestMapping("/api/collections") public class CollectionController{
private final CollectionRepository repo;private final WasteClient waste;private final RabbitTemplate rabbit;
public CollectionController(CollectionRepository r,WasteClient w,RabbitTemplate q){repo=r;waste=w;rabbit=q;}
@GetMapping public List<Response> all(){return repo.findAll().stream().map(this::dto).toList();}
@PostMapping @ResponseStatus(HttpStatus.CREATED) public Response create(@Valid @RequestBody Create in){
try{waste.find(in.wasteTypeId());}catch(Exception e){throw new org.springframework.web.server.ResponseStatusException(HttpStatus.BAD_REQUEST,"Type de déchet invalide ou service indisponible");}
CollectionRequest c=repo.save(new CollectionRequest(in.wasteTypeId(),in.collectionPoint(),in.estimatedKg()));
rabbit.convertAndSend("ecotrack.exchange","collection.created",new Event(c.getId(),c.getWasteTypeId(),c.getCollectionPoint(),c.getEstimatedKg()));
return dto(c);}
private Response dto(CollectionRequest c){return new Response(c.getId(),c.getWasteTypeId(),c.getCollectionPoint(),c.getEstimatedKg(),c.getStatus(),c.getCreatedAt());}
public record Event(Long collectionId,Long wasteTypeId,String collectionPoint,Double estimatedKg){}
}