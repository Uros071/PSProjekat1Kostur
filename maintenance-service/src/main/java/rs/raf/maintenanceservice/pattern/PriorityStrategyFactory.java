package rs.raf.maintenanceservice.pattern;

import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class PriorityStrategyFactory {

    private final UrgentPriorityStrategy urgentStrategy;
    private final StandardPriorityStrategy standardStrategy;
    private final LowPriorityStrategy lowStrategy;

    public PriorityStrategy getStrategy(String taskName) {
        if (taskName == null) return standardStrategy;

        String lowerName = taskName.toLowerCase();

        if (lowerName.contains("cev") || lowerName.contains("vod") ||
                lowerName.contains("struj") || lowerName.contains("kvar") ||
                lowerName.contains("hitn") || lowerName.contains("krov") ||
                lowerName.contains("poplav") || lowerName.contains("klim")) {
            return urgentStrategy;
        }

        else if (lowerName.contains("trav") || lowerName.contains("bašt") ||
                lowerName.contains("bast") || lowerName.contains("čišć") ||
                lowerName.contains("cisc") || lowerName.contains("farb") ||
                lowerName.contains("estet") || lowerName.contains("korov")) {
            return lowStrategy;
        }

        return standardStrategy;
    }
}