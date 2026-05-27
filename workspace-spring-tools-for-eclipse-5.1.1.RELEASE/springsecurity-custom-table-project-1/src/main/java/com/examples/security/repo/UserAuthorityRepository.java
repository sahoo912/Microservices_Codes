package com.examples.security.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
 
import com.examples.security.entity.UserAuthority;
 
public interface UserAuthorityRepository extends JpaRepository<UserAuthority, Long> {
    List<UserAuthority> findByUserUsername(String username);
}
