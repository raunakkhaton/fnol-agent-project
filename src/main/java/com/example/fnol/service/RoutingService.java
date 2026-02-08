
package com.example.fnol.service;

import com.example.fnol.model.ExtractedFields;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RoutingService {

    public String decideRoute(ExtractedFields f, List<String> missing) {

        if (!missing.isEmpty()) return "Manual Review";

        if (f.getEstimatedDamage() != null && f.getEstimatedDamage() < 25000)
            return "Fast-track";

        return "Manual Review";
    }

    public String getReasoning(ExtractedFields f, List<String> missing) {
        if (!missing.isEmpty())
            return "Mandatory fields missing: " + missing;

        return "Basic routing applied";
    }
}
