package com.project.app.Ebook.service;

import com.project.app.Ebook.entity.AppUser;
import com.project.app.Ebook.repository.EbookQueryRepository;
import com.project.app.Ebook.repository.UserQueryRepository;
import com.project.app.Ebook.repository.UserQueryRepositoryImpl;
import com.project.app.Ebook.repository.UserRepository;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
public class UserService {
    private final UserQueryRepositoryImpl userQueryRepositoryImp;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();


    public UserService(UserRepository userRepository,UserQueryRepositoryImpl userQueryRepositoryImp) {
        this.userRepository = userRepository;
        this.userQueryRepositoryImp=userQueryRepositoryImp;

    }

    @Transactional
    public AppUser register(String username, String rawPassword) {
        AppUser user = new AppUser();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setRoles("USER");
        return userRepository.save(user);
    }
    @Transactional(readOnly = true)
    @PostAuthorize("returnObject.username == authentication.name or hasRole('ADMIN')")
    public AppUser getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
    @Transactional(readOnly = true)
    @PostAuthorize("returnObject.username == authentication.name or hasRole('ADMIN')")
    public AppUser getUserByUsernameQueryDsl(String username) {

        return userQueryRepositoryImp.findByUsernameWithQueryDsl(username);

    }

}
