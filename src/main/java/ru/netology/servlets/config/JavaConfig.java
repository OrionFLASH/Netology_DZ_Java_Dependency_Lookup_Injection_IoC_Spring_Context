package ru.netology.servlets.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.netology.servlets.repository.InMemoryPostRepository;
import ru.netology.servlets.repository.PostRepository;
import ru.netology.servlets.service.PostService;

/**
 * Конфигурация бинов Spring через Java (Java Config).
 * Все зависимости объявляются явно методами с аннотацией @Bean.
 * Используется в ветке feature/di-java (contextConfigLocation в web.xml указывает на этот класс).
 */
@Configuration
public class JavaConfig {

    /**
     * Репозиторий постов — единственный экземпляр в контексте.
     */
    @Bean
    public PostRepository postRepository() {
        return new InMemoryPostRepository();
    }

    /**
     * Сервис постов; зависимость PostRepository внедряется Spring автоматически.
     */
    @Bean
    public PostService postService(PostRepository postRepository) {
        return new PostService(postRepository);
    }
}
