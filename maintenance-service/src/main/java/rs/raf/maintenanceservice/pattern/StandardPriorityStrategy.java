package rs.raf.maintenanceservice.pattern;

import org.springframework.stereotype.Component;
import rs.raf.maintenanceservice.model.MaintenanceTask;

@Component
public class StandardPriorityStrategy implements PriorityStrategy {
    @Override
    public String calculatePriority(MaintenanceTask task) {
        return "STANDARD - Redovno održavanje (Rok: 7 dana)";
    }
}