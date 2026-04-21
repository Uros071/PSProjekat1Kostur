package rs.raf.accommodationservice.repository;

import rs.raf.accommodationservice.model.Unit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UnitRepository extends JpaRepository<Unit, Long> {

    @Query("SELECT u FROM Unit u WHERE " +
            "(:type IS NULL OR LOWER(u.unitType) = LOWER(:type)) AND " +
            "(:maxPrice IS NULL OR u.basePricePerNight <= :maxPrice)")
    List<Unit> filterUnits(@Param("type") String type, @Param("maxPrice") Double maxPrice);
}
