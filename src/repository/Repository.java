package repository;

import java.util.List;

public interface Repository<T> {
    void add(T item);
    List<T> getAll();
    boolean delete(int nim);
}
