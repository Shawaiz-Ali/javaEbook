package com.project.app.Ebook.controller;

import com.project.app.Ebook.dto.ApiResponse;
import com.project.app.Ebook.service.EbookService;
import com.project.app.Ebook.entity.EbookEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/ebooks")
public class EbookController {
    private final EbookService ebookService;

    public EbookController(EbookService ebookService) {
        this.ebookService = ebookService;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public ResponseEntity<ApiResponse<List<EbookEntity>>> list() {
        List<EbookEntity> ebooks = ebookService.listAll();
        ApiResponse<List<EbookEntity>> response = new ApiResponse<>(true, "Ebooks retrieved successfully", ebooks);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public ResponseEntity<ApiResponse<EbookEntity>> create(@RequestBody EbookEntity ebook) {
        EbookEntity createdEbook = ebookService.create(ebook);
        ApiResponse<EbookEntity> response = new ApiResponse<>(true, "Ebook created successfully", createdEbook);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')or hasRole('USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        ebookService.delete(id);
        ApiResponse<Void> response = new ApiResponse<>(true, "Ebook deleted successfully", null);
        return ResponseEntity.ok(response);
    }
}
