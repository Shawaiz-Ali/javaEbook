package com.project.app.Ebook.controller;



import com.project.app.Ebook.entity.AppUser;
import com.project.app.Ebook.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{username}")
    public AppUser getUser(@PathVariable String username) {
        return userService.getUserByUsernameQueryDsl(username);
    }
}
