package com.project.app.Ebook.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QEbookEntity is a Querydsl query type for EbookEntity
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QEbookEntity extends EntityPathBase<EbookEntity> {

    private static final long serialVersionUID = -1242365931L;

    public static final QEbookEntity ebookEntity = new QEbookEntity("ebookEntity");

    public final DateTimePath<java.time.LocalDateTime> createdAt = createDateTime("createdAt", java.time.LocalDateTime.class);

    public final StringPath description = createString("description");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath name = createString("name");

    public QEbookEntity(String variable) {
        super(EbookEntity.class, forVariable(variable));
    }

    public QEbookEntity(Path<? extends EbookEntity> path) {
        super(path.getType(), path.getMetadata());
    }

    public QEbookEntity(PathMetadata metadata) {
        super(EbookEntity.class, metadata);
    }

}

