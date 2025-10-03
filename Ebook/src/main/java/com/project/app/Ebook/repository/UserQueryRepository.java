package com.project.app.Ebook.repository;

import com.project.app.Ebook.entity.AppUser;



public interface UserQueryRepository {

    AppUser findByUsernameWithQueryDsl(String username);
}
