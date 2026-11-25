package com.hitecart.deliverysystem.runner;

import com.hitecart.deliverysystem.dao.DeliveryPointCategoryRepository;
import com.hitecart.deliverysystem.dao.RoleRepository;
import com.hitecart.deliverysystem.dao.UserRepository;
import com.hitecart.deliverysystem.model.DeliveryPointCategory;
import com.hitecart.deliverysystem.model.Role;
import com.hitecart.deliverysystem.model.User;
import com.hitecart.deliverysystem.model.enums.RoleType;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;

@Component
@RequiredArgsConstructor
public class InitialSetupRunner implements ApplicationRunner {

    private static final String SETUP_KEY = "initial-setup-v1";
    private static final int SYSTEM_ACTOR_ID = 0; // Convention de ton projet.

    private final JdbcTemplate jdbc;
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final DeliveryPointCategoryRepository categoryRepository;
    private final PasswordEncoder passwordEncoder;
    private final Environment environment;

    /**
     * Initialise la base une seule fois. Le marqueur et les données sont
     * enregistrés dans la même transaction. En cas d'échec, le prochain
     * démarrage peut reprendre l'installation.
     */
    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        // PostgreSQL libère ce verrou à la fin de la transaction.
        // Il protège aussi le premier démarrage simultané de deux instances.
        jdbc.execute("SELECT pg_advisory_xact_lock(177420, 1)");

        jdbc.execute("""
                CREATE TABLE IF NOT EXISTS ds_setup_history (
                    setup_key VARCHAR(80) PRIMARY KEY,
                    completed_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
                )
                """);

        Boolean completed = jdbc.queryForObject("""
                SELECT EXISTS (
                    SELECT 1 FROM ds_setup_history WHERE setup_key = ?
                )
                """, Boolean.class, SETUP_KEY);

        if (Boolean.TRUE.equals(completed)) {
            return;
        }

        Role adminRole =
        ensureRole(RoleType.ROLE_ADMIN);
        ensureRole(RoleType.ROLE_MANAGER);
        ensureRole(RoleType.ROLE_DISPATCHER);
        ensureRole(RoleType.ROLE_DRIVER);
        ensureRole(RoleType.ROLE_MECHANIC);
        ensureRole(RoleType.ROLE_FLEET_AGENT);


        ensureCategory("Standard-Range", "Livraison standard.", 0.0);
        ensureCategory("Mid-Range", "Livraison avec prestations supplémentaires.", 10.0);
        ensureCategory("Hight-End", "Livraison haut de gamme.", 20.0);

        if (!userRepository.existByRole(RoleType.ROLE_ADMIN)) {
            createAdmin(adminRole);
        }

        jdbc.update("INSERT INTO ds_setup_history (setup_key) VALUES (?)", SETUP_KEY);
    }

    private Role ensureRole(RoleType name) {
        return roleRepository.findByName(name).orElseGet(() ->
                roleRepository.save(Role.builder()
                        .name(name)
                        .createdBy(SYSTEM_ACTOR_ID)
                        .build()));
    }

    private void ensureCategory(String name, String description, double fees) {
        if (categoryRepository.findByName(name) != null) {
            return;
        }

        categoryRepository.save(DeliveryPointCategory.builder()
                .name(name)
                .description(description)
                .additionalFees(fees)
                .createdBy(SYSTEM_ACTOR_ID)
                .build());
    }

    private void createAdmin(Role adminRole) {
        String email = required("INITIAL_ADMIN_EMAIL").strip().toLowerCase(Locale.ROOT);
        String password = required("INITIAL_ADMIN_PASSWORD");

        if (email.length() > 254 || !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new IllegalStateException("INITIAL_ADMIN_EMAIL est invalide.");
        }
        if (password.codePointCount(0, password.length()) < 12
                || password.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new IllegalStateException(
                    "INITIAL_ADMIN_PASSWORD doit contenir au moins 12 caractères "
                            + "et au maximum 72 octets UTF-8.");
        }
        if (Boolean.TRUE.equals(userRepository.existsByEmailIgnoreCase(email))) {
            throw new IllegalStateException(
                    "L'adresse du premier administrateur appartient déjà à un compte.");
        }

        userRepository.saveAndFlush(User.builder()
                .email(email)
                .firstname("Admin")
                .lastname("Initial")
                .password(passwordEncoder.encode(password))
                .roles(List.of(adminRole))
                .enabled(true)
                .accountLocked(false)
                .createdBy(SYSTEM_ACTOR_ID)
                .build());
    }

    private String required(String key) {
        String value = environment.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Variable requise au premier démarrage : " + key);
        }
        return value;
    }
}
