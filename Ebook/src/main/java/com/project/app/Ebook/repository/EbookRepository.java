package com.project.app.Ebook.repository;

import com.project.app.Ebook.entity.EbookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface EbookRepository extends JpaRepository<EbookEntity,Long>{
    List<EbookEntity> searchByName(String namePart);
}
