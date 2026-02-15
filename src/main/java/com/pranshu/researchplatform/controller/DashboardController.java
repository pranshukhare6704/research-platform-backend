package com.pranshu.researchplatform.controller;

import com.pranshu.researchplatform.dto.DashboardResponse;
import com.pranshu.researchplatform.service.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private DocumentService documentService;

    @GetMapping
    public DashboardResponse getDashboard() {
        return documentService.getDashboardData();
    }
}
