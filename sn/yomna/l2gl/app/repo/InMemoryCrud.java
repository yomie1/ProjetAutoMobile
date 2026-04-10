package yomna.l2gl.app.repo;

import java.util.*;
import java.util.Optional;
import yomna.l2gl.app.model.Identifiable;

public class InMemoryCrud<T extends Identifiable> implements Crud<T> {
    private Map<Long, T> storage = new HashMap<>();

    @Override
    public void create(T t) {
        if (storage.containsKey(t.getId())) throw new IllegalArgumentException("ID existe déjà");
        storage.put(t.getId(), t);
    }

    @Override
    public T read(Long id) {
        return storage.get(id);
    }

    public Optional<T> readOpt(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public void update(T t) {
        if (!storage.containsKey(t.getId())) throw new IllegalArgumentException("ID inexistant");
        storage.put(t.getId(), t);
    }

    @Override
    public void delete(Long id) {
        storage.remove(id);
    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }
}