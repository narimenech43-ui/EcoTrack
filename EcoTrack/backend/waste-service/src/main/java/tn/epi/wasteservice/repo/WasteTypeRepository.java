package tn.epi.wasteservice.repo;
import org.springframework.data.jpa.repository.JpaRepository;import tn.epi.wasteservice.domain.WasteType;
public interface WasteTypeRepository extends JpaRepository<WasteType,Long>{boolean existsByNameIgnoreCase(String name);}