package tn.epi.wasteservice.api;
import java.util.*;import org.springframework.web.bind.annotation.*;import org.springframework.http.*;import org.springframework.web.server.ResponseStatusException;
import tn.epi.wasteservice.domain.WasteType;import tn.epi.wasteservice.repo.WasteTypeRepository;
@RestController @RequestMapping("/api/waste-types") public class WasteTypeController{
private final WasteTypeRepository repo; public WasteTypeController(WasteTypeRepository r){repo=r;}
@GetMapping public List<WasteType> all(){return repo.findAll();}
@GetMapping("/{id}") public WasteType one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
@PostMapping public WasteType create(@RequestBody Input i){if(repo.existsByNameIgnoreCase(i.name()))throw new ResponseStatusException(HttpStatus.CONFLICT);return repo.save(new WasteType(i.name(),i.description(),i.recyclable()));}
public record Input(String name,String description,boolean recyclable){}
}