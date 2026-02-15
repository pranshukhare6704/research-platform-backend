package com.pranshu.researchplatform.repository;

import com.pranshu.researchplatform.model.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.data.domain.Pageable;

public interface DocumentRepository extends JpaRepository<Document, Long> {
    List<Document> findByExtractedTextContainingIgnoreCase(String keyword);

    List<Document> findAllByOrderByUploadDateDesc(Pageable pageable);
}