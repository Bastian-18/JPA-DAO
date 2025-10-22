package Services.interfaces;

import entities.Autor;

import java.util.List;

public interface ICRUD {
    <T> List<Autor> getAll(String namedQuery, Class<T> clazz);
    <T> void insert(T entity);
    <T> void update(T entity);
    <T> void delete(T entity);

    <T> T findById(Integer id, Class<T> clazz);


}


