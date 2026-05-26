package repository;

import models.CampusEntity;
import java.io.Serializable;
import java.util.ArrayList;

public class CampusRepository<T extends CampusEntity>
        implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<T> items = new ArrayList<>();

    public void add(T item) {
        items.add(item);
    }

    public void remove(T item) {
        items.remove(item);
    }

    public ArrayList<T> getAll() {
        return items;
    }

    public int size() {
        return items.size();
    }

    public T findById(String id) {

        for (T t : items) {

            if (t.getEntityID()
                    .equalsIgnoreCase(id)) {

                return t;
            }
        }

        return null;
    }
}