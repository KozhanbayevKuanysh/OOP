package lab3.problem3;

public class Main {
    public static void main(String[] args) {

        MyCollection<Integer> list = new MyList<>();
        list.add(1);
        list.add(1);
        System.out.println(list.size());

        MyCollection<Integer> set = new MySet<>();
        set.add(1);
        set.add(1);
        System.out.println(set.size());
    }
}
