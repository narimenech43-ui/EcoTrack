package tn.epi.treatmentservice.domain;
import jakarta.persistence.*;import java.time.Instant;
@Entity @Table(name="treatment_records") public class TreatmentRecord{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;private Long collectionId;private Double receivedKg;private Double recycledKg;private String process;private Instant treatedAt;
protected TreatmentRecord(){} public TreatmentRecord(Long c,Double r,Double rec,String p){collectionId=c;receivedKg=r;recycledKg=rec;process=p;treatedAt=Instant.now();}
public Long getId(){return id;}public Long getCollectionId(){return collectionId;}public Double getReceivedKg(){return receivedKg;}public Double getRecycledKg(){return recycledKg;}public String getProcess(){return process;}public Instant getTreatedAt(){return treatedAt;}
}