package HeapAndPriorityQueue;

import java.util.Collections;
import java.util.PriorityQueue;

public class Main {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        pq.offer(5);
        pq.offer(2);
        pq.offer(8);
        pq.offer(1);
        pq.offer(4);

        while (!pq.isEmpty()) {
            System.out.print(pq.poll() + " ");
        }
    }
}
