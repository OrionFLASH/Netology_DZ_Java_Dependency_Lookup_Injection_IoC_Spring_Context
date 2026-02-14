package ru.netology.servlets.service;

import org.springframework.stereotype.Service;
import ru.netology.servlets.model.Post;
import ru.netology.servlets.repository.PostRepository;

import java.util.List;
import java.util.Optional;

/**
 * Сервисный слой для работы с постами.
 * Делегирует операции репозиторию; при необходимости здесь можно добавить бизнес-логику.
 * Аннотация @Service используется в ветке feature/di-annotation для регистрации бина в Spring.
 */
@Service
public final class PostService {

    private final PostRepository repository;

    /**
     * Создаёт сервис с заданным репозиторием (внедрение зависимости).
     *
     * @param repository репозиторий постов
     */
    public PostService(PostRepository repository) {
        this.repository = repository;
    }

    /** Сохраняет пост (создание при id=0, обновление иначе). */
    public Post save(Post post) {
        return repository.save(post);
    }

    /** Возвращает пост по id. */
    public Optional<Post> findById(long id) {
        return repository.findById(id);
    }

    /** Возвращает список всех постов. */
    public List<Post> findAll() {
        return repository.findAll();
    }

    /** Удаляет пост по id. */
    public boolean removeById(long id) {
        return repository.removeById(id);
    }
}
