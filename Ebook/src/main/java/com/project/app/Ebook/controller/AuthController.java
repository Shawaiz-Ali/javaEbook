package com.project.app.Ebook.controller;
import com.project.app.Ebook.dto.ApiResponse;
import com.project.app.Ebook.dto.AuthRequest;
import com.project.app.Ebook.dto.AuthResponse;
import com.project.app.Ebook.entity.AppUser;
import com.project.app.Ebook.repository.UserRepository;
import com.project.app.Ebook.service.UserService;
import com.project.app.Ebook.util.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    public AuthController(UserService userService, UserRepository userRepository, JwtUtil jwtUtil, AuthenticationManager authenticationManager) {
        this.userService = userService;
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest req) {
        AppUser created = userService.register(req.getUsername(), req.getPassword());
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword())
        );
        AppUser user = userRepository.findByUsername(req.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        SecurityContextHolder.getContext().setAuthentication(auth);
        String token = jwtUtil.generateToken(user.getUsername(),user.getRoles());
      //  String token = jwtUtil.generateToken(req.getUsername());
        return ResponseEntity.ok(ApiResponse.success(new AuthResponse(token), "Login successful"));
    }


}
