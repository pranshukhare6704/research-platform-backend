package com.pranshu.researchplatform.service;

import com.pranshu.researchplatform.model.Document;
import com.pranshu.researchplatform.repository.DocumentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.PageRequest;

import com.pranshu.researchplatform.dto.DashboardResponse;

@Service
public class DocumentService {

    @Autowired
    private DocumentRepository documentRepository;

    @Value("${file.upload-dir}")
    private String uploadDir;

    //  below part for Upload and Save
    public Document saveDocument(MultipartFile file) throws IOException {

        // Create upload folder if not exists
        File folder = new File(uploadDir);
        if (!folder.exists()) {
            folder.mkdirs();   // here we used mkdirs() instead of mkdir
        }

        // Save file to disk
        String filePath = uploadDir + File.separator + file.getOriginalFilename();
        File savedFile = new File(filePath);
        file.transferTo(savedFile);

        // this is pdf text extraction part
        String extractedText = "";

        try (org.apache.pdfbox.pdmodel.PDDocument pdfDocument =
                     org.apache.pdfbox.pdmodel.PDDocument.load(savedFile)) {

            org.apache.pdfbox.text.PDFTextStripper pdfStripper =
                    new org.apache.pdfbox.text.PDFTextStripper();

            extractedText = pdfStripper.getText(pdfDocument);
        }

        // below I am saving metadata in database
        Document document = new Document();
        document.setFileName(file.getOriginalFilename());
        document.setFilePath(filePath);
        document.setExtractedText(extractedText);
        document.setUploadDate(LocalDateTime.now());

        return documentRepository.save(document);
    }

    //  this is to get All Documents
    public List<Document> getAllDocuments() {
        return documentRepository.findAll();
    }

    // this is to get By ID
    public Document getDocumentById(Long id) {
        Optional<Document> doc = documentRepository.findById(id);
        return doc.orElse(null);
    }

    public List<Document> searchDocuments(String keyword) {
        return documentRepository.findByExtractedTextContainingIgnoreCase(keyword);
    }

    public DashboardResponse getDashboardData() {

        long totalDocs = documentRepository.count();

        List<Document> recentDocs =
                documentRepository.findAllByOrderByUploadDateDesc(PageRequest.of(0, 5));

        return new DashboardResponse(totalDocs, recentDocs);
    }

}