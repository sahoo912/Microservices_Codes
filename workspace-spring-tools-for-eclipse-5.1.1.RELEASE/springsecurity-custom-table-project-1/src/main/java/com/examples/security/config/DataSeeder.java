package com.examples.security.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
 
import com.examples.security.entity.UserAccount;
import com.examples.security.entity.UserAuthority;
import com.examples.security.repo.UserAccountRepository;
import com.examples.security.repo.UserAuthorityRepository;
 
@Configuration
public class DataSeeder {
 
    @Bean
    CommandLineRunner seedUsers(UserAccountRepository users,
                                UserAuthorityRepository auths,
                                PasswordEncoder encoder) {
        return args -> {
            if (users.findByUsername("alice").isEmpty()) {
            	UserAccount alice = new UserAccount();
            	//alice.setUsername("alice");
            	alice.setPassword(encoder.encode("12345"));
            	alice.setEnabled(true);
            	alice.setAccountNonExpired(true);
            	alice.setAccountNonLocked(true);
            	alice.setCredentialsNonExpired(true);
            	 
            	alice = users.save(alice);
                
                UserAuthority userRole = new UserAuthority();
                userRole.setUser(alice);
                userRole.setAuthority("ROLE_USER");
                 
                auths.save(userRole);
            }
            
//            if (users.findByUsername("admin").isEmpty()) {
//                var admin = users.save(
//                        UserAccount.builder()
//                                .username("admin")
//                                .password(encoder.encode("admin123"))
//                                .enabled(true)
//                                .accountNonExpired(true)
//                                .accountNonLocked(true)
//                                .credentialsNonExpired(true)
//                                .build()
//                );
//                auths.save(UserAuthority.builder().user(admin).authority("ROLE_ADMIN").build());
//                auths.save(UserAuthority.builder().user(admin).authority("ROLE_USER").build());
//            }
        };
        
    }
}