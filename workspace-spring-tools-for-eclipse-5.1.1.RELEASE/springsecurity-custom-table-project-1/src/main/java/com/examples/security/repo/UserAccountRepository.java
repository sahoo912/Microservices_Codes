package com.examples.security.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
 
import com.examples.security.entity.UserAccount;
 
public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
    Optional<UserAccount> findByUsername(String username);
}
