
import java.util.*;
import java.io.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    static StringTokenizer st;
    static int N;

    public static void input() throws IOException {
        st = new StringTokenizer(br.readLine().trim());
        N = Integer.parseInt(st.nextToken());
    }

    public static void solve() throws IOException {
        // 돌은 1개 또는 3개 가져갈 수 있음
        // 홀수 개의 돌이면 SK 승리
        // 짝수 개의 돌이면 CY 승리

        if (N % 2 == 1) {
            bw.write("SK");
        } else {
            bw.write("CY");
        }
    }

    public static void main(String[] args) throws IOException {
        input();
        solve();
        output();
    }

    public static void output() throws IOException {
        bw.flush();
        bw.close();
    }
}
