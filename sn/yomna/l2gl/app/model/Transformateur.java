package yomna.l2gl.app.model;

@FunctionalInterface
public interface Transformateur<T, R> {
    R transformer(T t);
}
