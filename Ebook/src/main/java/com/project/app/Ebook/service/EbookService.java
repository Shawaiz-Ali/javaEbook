package com.project.app.Ebook.service;

import  com.project.app.Ebook.entity.EbookEntity;
import com.project.app.Ebook.repository.EbookQueryRepository;
import com.project.app.Ebook.repository.EbookQueryRepositoryImpl;
import  com.project.app.Ebook.repository.EbookRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
public class EbookService {
    private final EbookRepository ebookRepository;
    private final EbookQueryRepositoryImpl ebookQueryRepository;

    public EbookService(EbookRepository ebookRepository, EbookQueryRepositoryImpl ebookQueryRepository) {
        this.ebookRepository = ebookRepository;
        this.ebookQueryRepository = ebookQueryRepository;
    }


    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public List<EbookEntity> listAll() {
        return ebookRepository.findAll();
    }

    @Transactional
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public EbookEntity create(EbookEntity book) {
        return ebookRepository.save(book);
    }

    @Transactional
    @PreAuthorize("hasRole('ADMIN')or hasRole('USER')")
    public void delete(Long id) { ebookRepository.deleteById(id); }

    @Transactional(readOnly = true)
    public EbookEntity getUserByUsernameQueryDsl(String name) {

        return (EbookEntity) ebookQueryRepository.searchByName(name);
    }
}
