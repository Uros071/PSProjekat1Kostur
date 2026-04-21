package rs.raf.maintenanceservice.pattern;

import rs.raf.maintenanceservice.model.MaintenanceTask;

public interface PriorityStrategy {
    String calculatePriority(MaintenanceTask task);
}