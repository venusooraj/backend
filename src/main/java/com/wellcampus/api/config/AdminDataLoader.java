package com.wellcampus.api.config;

import com.wellcampus.api.model.User;
import com.wellcampus.api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AdminDataLoader implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        String adminEmail = "admin@wellcampus.edu";
        Optional<User> adminOpt = userRepository.findByEmail(adminEmail);
        
        if (adminOpt.isEmpty()) {
            User admin = new User();
            admin.setName("System Administrator");
            admin.setEmail(adminEmail);
            admin.setPassword("admin123");
            admin.setRole("admin");
            admin.setAge(35);
            admin.setPhone("+1234567890");
            
            userRepository.save(admin);
            System.out.println("Default Admin account created: " + adminEmail);
        }
    }
}
