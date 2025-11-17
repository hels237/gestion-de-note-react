package com.university.ManageNotes.service;

import com.university.ManageNotes.model.Role;
import com.university.ManageNotes.model.Users;
import com.university.ManageNotes.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@org.springframework.core.annotation.Order(1)
public class AdminInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Autowired(required = false)
    private SequenceService sequenceService;

    @Override
    public void run(String... args) throws Exception {
        try {
            // Optionnellement, essaie de réinitialiser la séquence si le service est disponible
            if (sequenceService != null) {
                try {
                    sequenceService.resetUserSequence();
                } catch (Exception e) {
                    System.out.println("⚠️ Sequence reset failed, continuing with admin creation: " + e.getMessage());
                }
            }
            
            createOrUpdateAdmin();
            System.out.println("✅ Admin initialization completed successfully");
        } catch (Exception e) {
            System.err.println("Admin creation failed, retrying: " + e.getMessage());
            try {
                // Retry once more
                Thread.sleep(500);
                createOrUpdateAdmin();
                System.out.println("✅ Admin initialization completed on retry");
            } catch (Exception ex) {
                System.err.println("🚨 CRITICAL: Admin user creation failed completely: " + ex.getMessage());
                // Log the error but don't crash the application
                ex.printStackTrace();
            }
        }
    }
    
    private void createOrUpdateAdmin() {
        Users admin = userRepository.findByUsername("admin").orElse(null);
        
        if (admin == null) {
            // Create new admin if doesn't exist
            admin = new Users();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin"));
            admin.setRole(Role.ADMIN);
            admin.setEmail("admin@example.com");
            admin.setFirstName("System");
            admin.setLastName("Administrator");
            admin.setActive(true);
            admin.setMustChangePassword(false);
            admin.setPhone("+1111111111");
            admin.setDepartment("Administration");
            System.out.println("✅ Admin user created with password: admin");
        } else {
            // Update existing admin
            admin.setPassword(passwordEncoder.encode("admin"));
            admin.setActive(true);
            System.out.println("✅ Admin user updated with password: admin");
        }

        userRepository.save(admin);
    }
    

}
