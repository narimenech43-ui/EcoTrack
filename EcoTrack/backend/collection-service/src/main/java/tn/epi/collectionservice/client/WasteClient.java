package tn.epi.collectionservice.client;
import org.springframework.cloud.openfeign.FeignClient;import org.springframework.web.bind.annotation.*;import java.util.Map;
@FeignClient(name="waste-service",url="${ecotrack.waste-url:http://localhost:8081}")
public interface WasteClient{@GetMapping("/api/waste-types/{id}") Map<String,Object> find(@PathVariable("id") Long id);}