package rs.raf.maintenanceservice.pattern;

import org.springframework.stereotype.Component;
import rs.raf.maintenanceservice.model.MaintenanceTask;

@Component
public class LowPriorityStrategy implements PriorityStrategy {
    @Override
    public String calculatePriority(MaintenanceTask task) {
        return "NISKI PRIORITET (LOW) - Estetsko održavanje (Rok: 14 dana)";
    }
}