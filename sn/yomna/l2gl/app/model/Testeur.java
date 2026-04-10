package yomna.l2gl.app.model;

@FunctionalInterface
public interface Testeur<T> {
    boolean tester(T t);
}
