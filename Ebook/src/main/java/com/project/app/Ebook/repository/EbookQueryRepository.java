package com.project.app.Ebook.repository;

import com.project.app.Ebook.entity.EbookEntity;

import java.util.List;

public interface EbookQueryRepository {
    List<EbookEntity> searchByName(String name);
}
