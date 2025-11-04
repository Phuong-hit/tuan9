import java.util.*;

public class ListSortable<E extends Comparable<E>> {
    private List<E> list = new ArrayList<>();

    public void add(E e) {
        list.add(e);
    }

    public void sort() {
        Collections.sort(list);
    }

    public void print() {
        for (E e : list) {
            System.out.println(e);
        }
    }
}
