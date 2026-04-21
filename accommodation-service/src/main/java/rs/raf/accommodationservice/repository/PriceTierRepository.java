package rs.raf.accommodationservice.repository;

import rs.raf.accommodationservice.model.PriceTier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PriceTierRepository extends JpaRepository<PriceTier, Long> {
}
