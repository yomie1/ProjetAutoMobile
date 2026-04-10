package yomna.l2gl.app.repo;

import java.util.List;
import yomna.l2gl.app.model.Identifiable;

public interface Crud<T extends Identifiable> {
    void create(T t);
    T read(Long id);
    void update(T t);
    void delete(Long id);
    List<T> findAll();
}
