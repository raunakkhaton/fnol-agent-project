
package com.example.fnol.controller;

import com.example.fnol.model.ClaimDecision;
import com.example.fnol.model.ExtractedFields;
import com.example.fnol.service.DocumentExtractionService;
import com.example.fnol.service.RoutingService;
import com.example.fnol.service.ValidationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/claims")
public class ClaimController {

    @Autowired
    private DocumentExtractionService extractionService;

    @Autowired
    private ValidationService validationService;

    @Autowired
    private RoutingService routingService;

    @PostMapping("/process")
    public ClaimDecision process(@RequestParam("file") MultipartFile file) throws Exception {

        ExtractedFields fields = extractionService.extract(file);

        List<String> missing = validationService.validate(fields);

        String route = routingService.decideRoute(fields, missing);

        String reason = routingService.getReasoning(fields, missing);

        ClaimDecision decision = new ClaimDecision();
        decision.setExtractedFields(fields);
        decision.setMissingFields(missing);
        decision.setRecommendedRoute(route);
        decision.setReasoning(reason);

        return decision;
    }
}
