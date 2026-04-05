package sn.aaytaah.l2gl.app.repo;

import sn.aaytaah.l2gl.app.model.Identifiable;
import java.util.*;

public class InMemoryCrud<T extends Identifiable> implements Crud<T> {

    private Map<Long, T> storage = new HashMap<>();

    @Override
    public void create(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entité null interdite");
        }

        Long id = entity.getId();

        if (storage.containsKey(id)) {
            throw new IllegalArgumentException("ID déjà existant : " + id);
        }

        storage.put(id, entity);
    }

    @Override
    public T read(Long id) {
        if (!storage.containsKey(id)) {
            throw new IllegalArgumentException("ID introuvable : " + id);
        }

        return storage.get(id);
    }

    @Override
    public void update(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entité null interdite");
        }

        Long id = entity.getId();

        if (!storage.containsKey(id)) {
            throw new IllegalArgumentException("Impossible de modifier, ID inexistant : " + id);
        }

        storage.put(id, entity);
    }

    @Override
    public void delete(Long id) {
        if (!storage.containsKey(id)) {
            throw new IllegalArgumentException("Impossible de supprimer, ID inexistant : " + id);
        }

        storage.remove(id);
    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Optional<T> readOpt(Long id) {
        return Optional.ofNullable(storage.get(id));
    }
}
