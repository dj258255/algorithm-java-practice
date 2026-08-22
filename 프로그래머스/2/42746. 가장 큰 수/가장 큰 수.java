import java.util.*;

class Solution {
    public String solution(int[] numbers) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a, b) -> {
                String sa = String.valueOf(a);
                String sb = String.valueOf(b);
                return (sb + sa).compareTo(sa + sb);
            }
        );
        StringBuilder result = new StringBuilder();
        for (int number : numbers) {
            pq.add(number);
        }
        while (!pq.isEmpty()) {
            result.append(pq.poll());
        }
        return result.charAt(0) == '0' ? "0" : result.toString();
    }
}