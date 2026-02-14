package ru.netology.servlets.repository;

import org.springframework.stereotype.Repository;
import ru.netology.servlets.model.Post;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Потокобезопасная in-memory реализация репозитория постов.
 * Использует ConcurrentHashMap и AtomicLong для корректной работы при конкурентных вызовах.
 * Аннотация @Repository используется в ветке feature/di-annotation для регистрации бина в Spring.
 */
@Repository
public final class InMemoryPostRepository implements PostRepository {

    private final ConcurrentHashMap<Long, Post> storage = new ConcurrentHashMap<>();
    /** Счётчик для присвоения id новым постам. Инкремент атомарный. */
    private final AtomicLong idCounter = new AtomicLong(1L);

    @Override
    public Post save(Post post) {
        if (post == null) {
            throw new IllegalArgumentException("post не может быть null");
        }
        if (post.getId() == 0) {
            long newId = idCounter.getAndIncrement();
            Post toSave = new Post(newId, post.getContent());
            storage.put(newId, toSave);
            return toSave;
        }
        Post existing = storage.get(post.getId());
        if (existing == null) {
            storage.put(post.getId(), new Post(post.getId(), post.getContent()));
            return post;
        }
        existing.setContent(post.getContent());
        return existing;
    }

    @Override
    public Optional<Post> findById(long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Post> findAll() {
        List<Post> list = new ArrayList<>(storage.values());
        list.sort(Comparator.comparingLong(Post::getId));
        return List.copyOf(list);
    }

    @Override
    public boolean removeById(long id) {
        return storage.remove(id) != null;
    }
}
