import java.util.ArrayList;

public class p1 {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(84);
        marks.add(55);
        marks.add(76);
        marks.add(55);
        marks.add(91);
        Integer removed = marks.remove(0);
        System.out.println(removed);
        System.out.println(marks);
    }

}
