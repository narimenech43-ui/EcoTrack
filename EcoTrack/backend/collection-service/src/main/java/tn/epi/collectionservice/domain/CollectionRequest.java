package tn.epi.collectionservice.domain;
import jakarta.persistence.*;import java.time.Instant;
@Entity @Table(name="collection_requests") public class CollectionRequest{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;private Long wasteTypeId;private String collectionPoint;private Double estimatedKg;private String status;private Instant createdAt;
protected CollectionRequest(){} public CollectionRequest(Long w,String p,Double kg){wasteTypeId=w;collectionPoint=p;estimatedKg=kg;status="PENDING";createdAt=Instant.now();}
public Long getId(){return id;}public Long getWasteTypeId(){return wasteTypeId;}public String getCollectionPoint(){return collectionPoint;}public Double getEstimatedKg(){return estimatedKg;}public String getStatus(){return status;}public Instant getCreatedAt(){return createdAt;}
}