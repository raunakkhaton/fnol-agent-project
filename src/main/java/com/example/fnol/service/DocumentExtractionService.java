
package com.example.fnol.service;

import com.example.fnol.model.ExtractedFields;
import com.example.fnol.util.PDFParserUtil;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class DocumentExtractionService {

    public ExtractedFields extract(MultipartFile file) throws Exception {

        String text = PDFParserUtil.extractText(file);

        ExtractedFields fields = new ExtractedFields();
        fields.setDescription(text.substring(0, Math.min(200, text.length())));
        return fields;
    }
}
