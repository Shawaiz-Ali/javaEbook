package com.project.app.Ebook.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.project.app.Ebook.entity.AppUser;
import java.util.Optional;

public interface UserRepository extends JpaRepository<AppUser, Long>{
    Optional<AppUser> findByUsername(String username);
}
