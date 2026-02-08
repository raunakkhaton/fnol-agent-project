
package com.example.fnol.service;

import com.example.fnol.model.ExtractedFields;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ValidationService {

    public List<String> validate(ExtractedFields f) {

        List<String> missing = new ArrayList<>();

        if (f.getDescription() == null) {
            missing.add("Description");
        }

        return missing;
    }
}
