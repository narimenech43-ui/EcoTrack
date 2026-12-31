package tn.epi.wasteservice.domain;
import jakarta.persistence.*;
@Entity @Table(name="waste_types")
public class WasteType{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@Column(nullable=false,unique=true) private String name;
private String description; private boolean recyclable;
protected WasteType(){}
public WasteType(String n,String d,boolean r){name=n;description=d;recyclable=r;}
public Long getId(){return id;} public String getName(){return name;} public String getDescription(){return description;} public boolean isRecyclable(){return recyclable;}
}