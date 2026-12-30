import java.util.ArrayList;
import java.util.Scanner;

public class p6 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<Integer> al = new ArrayList<>();
        int n = scan.nextInt();
        for (int i = 0; i <= n - 1; i++) {
            al.add(scan.nextInt());
        }
        System.out.println("Traversing using for loop");
        for (int i = 0; i <= al.size() - 1; i++) {
            System.out.println(al.get(i));
        }
        scan.close();
    }
}
