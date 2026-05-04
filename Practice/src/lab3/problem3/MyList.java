package lab3.problem3;

import java.util.ArrayList;

public class MyList<T> implements MyCollection<T> {
    private ArrayList<T> list = new ArrayList<>();

    @Override
    public boolean add(T element) {
        return list.add(element);
    }

    @Override
    public boolean remove(T element) {
        return list.remove(element);
    }

    @Override
    public boolean contains(T element) {
        return list.contains(element);
    }

    @Override
    public int size() {
        return list.size();
    }

    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    @Override
    public void clear() {
        list.clear();
    }
}