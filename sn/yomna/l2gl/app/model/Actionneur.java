package yomna.l2gl.app.model;

@FunctionalInterface
public interface Actionneur<T> {
    void agir(T t);
}
