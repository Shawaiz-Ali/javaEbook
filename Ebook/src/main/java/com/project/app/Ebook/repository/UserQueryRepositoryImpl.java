package com.project.app.Ebook.repository;

import com.project.app.Ebook.entity.AppUser;
import com.project.app.Ebook.entity.QAppUser;
import com.querydsl.jpa.impl.JPAQueryFactory;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class UserQueryRepositoryImpl implements UserQueryRepository {
    private final JPAQueryFactory queryFactory;

    public UserQueryRepositoryImpl(JPAQueryFactory queryFactory) {
        this.queryFactory = queryFactory;
    }


    @Override
    public AppUser findByUsernameWithQueryDsl(String username) {
        QAppUser user = QAppUser.appUser;
        return queryFactory
                .selectFrom(user)
                .where(user.username.eq(username))
                .fetchOne();
    }
}
