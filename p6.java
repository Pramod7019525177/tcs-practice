import java.util.PriorityQueue;
import java.util.Scanner;

public class p6 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        PriorityQueue<String> pq = new PriorityQueue<String>();
        int n = scan.nextInt();
        for (int i = 1; i <= n; i++) {
            pq.offer(scan.next());
        }
        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }
        scan.close();
    }
}
