package com.huerto_hogar.huerto.hogar.config;

import com.huerto_hogar.huerto.hogar.model.Category;
import com.huerto_hogar.huerto.hogar.model.User;
import com.huerto_hogar.huerto.hogar.repository.CategoryRepository;
import com.huerto_hogar.huerto.hogar.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        initializeCategories();
        initializeAdminUser();
    }

    private void initializeCategories() {
        if (categoryRepository.count() == 0) {
            List<Category> categories = List.of(
                    Category.builder()
                            .slug("frutas-frescas")
                            .name("Frutas Frescas")
                            .description("Las mejores frutas frescas de temporada directamente del huerto a tu mesa.")
                            .image("/images/categories/frutas.jpg")
                            .build(),
                    Category.builder()
                            .slug("verduras-organicas")
                            .name("Verduras Orgánicas")
                            .description("Verduras cultivadas de forma orgánica, sin pesticidas ni químicos.")
                            .image("/images/categories/verduras.jpg")
                            .build(),
                    Category.builder()
                            .slug("productos-organicos")
                            .name("Productos Orgánicos")
                            .description("Productos elaborados con ingredientes 100% orgánicos.")
                            .image("/images/categories/organicos.jpg")
                            .build(),
                    Category.builder()
                            .slug("productos-lacteos")
                            .name("Productos Lácteos")
                            .description("Lácteos frescos de productores locales.")
                            .image("/images/categories/lacteos.jpg")
                            .build()
            );

            categoryRepository.saveAll(categories);
            log.info("Categorías inicializadas correctamente");
        }
    }

    private void initializeAdminUser() {
        if (!userRepository.existsByEmail("admin@huertohogar.com")) {
            User admin = User.builder()
                    .fullName("Administrador")
                    .email("admin@huertohogar.com")
                    .password(passwordEncoder.encode("admin123"))
                    .isAdmin(true)
                    .createdAt(LocalDateTime.now())
                    .build();

            userRepository.save(admin);
            log.info("Usuario administrador creado: admin@huertohogar.com / admin123");
        }
    }
}
