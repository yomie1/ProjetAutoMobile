package yomna.l2gl.app.model;

@FunctionalInterface
public interface Comparateur<T> {
    int comparer(T t1, T t2);
}
