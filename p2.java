import java.util.ArrayList;

public class p2 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(23);
        list.add(24);
        list.add(25);
        list.add(26);
        list.add(27);
        Integer removed = list.remove(2);

        System.out.println("This number is removed by list: " + removed);
        System.out.println(list);
    }
}
