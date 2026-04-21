package rs.raf.maintenanceservice.pattern;

import org.springframework.stereotype.Component;
import rs.raf.maintenanceservice.model.MaintenanceTask;

@Component
public class UrgentPriorityStrategy implements PriorityStrategy {
    @Override
    public String calculatePriority(MaintenanceTask task) {
        return "HITNO (URGENT) - Rešiti u roku od 24h!";
    }
}