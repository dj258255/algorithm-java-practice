
import java.util.*;
import java.io.*;

public class Main {
    static BufferedReader br;
    static BufferedWriter bw;
    static StringTokenizer st;

    public static void main(String[] args) throws IOException {
        input();
        output();
    }

    public static void input() throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        bw = new BufferedWriter(new OutputStreamWriter(System.out));

        st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> {
                    if (a[1] != b[1]) return Integer.compare(b[1], a[1]);
                    if (a[2] != b[2]) return Integer.compare(b[2], a[2]);
                    return Integer.compare(b[3], a[3]);
                }
        );

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            int num = Integer.parseInt(st.nextToken());
            int gold = Integer.parseInt(st.nextToken());
            int silver = Integer.parseInt(st.nextToken());
            int bronze = Integer.parseInt(st.nextToken());

            pq.add(new int[]{num, gold, silver, bronze});
        }

        int index = 0;
        int rank = 0;
        int[] prev = null;

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            index++;

            if (prev == null) {
                rank = 1;
            } else if (
                    prev[1] == cur[1] &&
                            prev[2] == cur[2] &&
                            prev[3] == cur[3]
            ) {
                //공동 등수이므로 rank 유지
            } else {
                rank = index;
            }

            if (cur[0] == K) {
                bw.write(String.valueOf(rank));
                break;
            }

            prev = cur;
        }
    }

    public static void output() throws IOException {
        bw.flush();
        bw.close();
    }
}
