package tn.epi.treatmentservice.api;
import java.util.*;import org.springframework.web.bind.annotation.*;import org.springframework.http.*;import jakarta.validation.Valid;import jakarta.validation.constraints.*;
import tn.epi.treatmentservice.domain.TreatmentRecord;import tn.epi.treatmentservice.repo.TreatmentRepository;
@RestController @RequestMapping("/api/treatments") public class TreatmentController{
private final TreatmentRepository repo;public TreatmentController(TreatmentRepository r){repo=r;}
@GetMapping public List<TreatmentRecord> all(){return repo.findAll();}
@PostMapping @ResponseStatus(HttpStatus.CREATED) public TreatmentRecord create(@Valid @RequestBody Input i){if(i.recycledKg()>i.receivedKg())throw new IllegalArgumentException("Quantité recyclée supérieure à la quantité reçue");return repo.save(new TreatmentRecord(i.collectionId(),i.receivedKg(),i.recycledKg(),i.process()));}
public record Input(@NotNull Long collectionId,@NotNull @Positive Double receivedKg,@NotNull @PositiveOrZero Double recycledKg,@NotBlank String process){}
}