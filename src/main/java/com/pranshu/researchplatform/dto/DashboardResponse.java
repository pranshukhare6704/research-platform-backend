package com.pranshu.researchplatform.dto;

import com.pranshu.researchplatform.model.Document;
import java.util.List;

public class DashboardResponse {

    private long totalDocuments;
    private List<Document> recentDocuments;

    public DashboardResponse(long totalDocuments, List<Document> recentDocuments) {
        this.totalDocuments = totalDocuments;
        this.recentDocuments = recentDocuments;
    }

    public long getTotalDocuments() {
        return totalDocuments;
    }

    public List<Document> getRecentDocuments() {
        return recentDocuments;
    }
}