package tn.epi.collectionservice.api.dto;
import jakarta.validation.constraints.*;import java.time.Instant;
public class CollectionDtos{
 public record Create(@NotNull Long wasteTypeId,@NotBlank String collectionPoint,@NotNull @Positive Double estimatedKg){}
 public record Response(Long id,Long wasteTypeId,String collectionPoint,Double estimatedKg,String status,Instant createdAt){}
}