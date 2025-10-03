package com.project.app.Ebook.repository;
import com.project.app.Ebook.entity.QEbookEntity;
import com.project.app.Ebook.entity.EbookEntity;
import com.querydsl.jpa.impl.JPAQueryFactory;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class EbookQueryRepositoryImpl implements EbookQueryRepository  {

    private final JPAQueryFactory queryFactory;

    public EbookQueryRepositoryImpl(JPAQueryFactory queryFactory) {
        this.queryFactory = queryFactory;
    }
    @Override
    public List<EbookEntity> searchByName(String name) {
        QEbookEntity project = QEbookEntity.ebookEntity;
        return queryFactory
                .selectFrom(project)
                .where(project.name.containsIgnoreCase(name))
                .fetch();
    }
}
