package com.HieuPahm.AniVerse.repository;

import com.HieuPahm.AniVerse.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthenticationUserRepository extends JpaRepository<User, Long> {
}
