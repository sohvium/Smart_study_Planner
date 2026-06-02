package com.studyplanner.repository;
import com.studyplanner.model.user;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepository extends JpaRepository<user, Long> {
    user findByUsername(String username);
}