import java.util.*;
import java.io.*;

public class Main {
    static BufferedReader br;
    static BufferedWriter bw;
    static StringTokenizer st;
    public static void main(String[] args) throws IOException{
        input();
        solve();
        output();
    }


    public static void input() throws IOException{
        br = new BufferedReader(new InputStreamReader(System.in));
        bw = new BufferedWriter(new OutputStreamWriter(System.out));
        st = new StringTokenizer(br.readLine().trim());
    }
    public static void solve() throws IOException{
        Set<Integer> set = new HashSet<>();
        int n = Integer.parseInt(st.nextToken());
        for(int i = 0; i< n; i++){
            st = new StringTokenizer(br.readLine().trim());
            String text = st.nextToken();
            if(text.equals("add")){
                int number  = Integer.parseInt(st.nextToken());
                set.add(number);
            } else if(text.equals("remove")){
                int number  = Integer.parseInt(st.nextToken());
                set.remove(number);
            } else if(text.equals("check")){
                int number  = Integer.parseInt(st.nextToken());
                if(set.contains(number)){
                    bw.write("1"+"\n");
                } else{
                    bw.write("0"+"\n");
                }
            } else if(text.equals("toggle")){
                int number  = Integer.parseInt(st.nextToken());
                if(set.contains(number)){
                    set.remove(number);
                } else  {
                    set.add(number);
                }
            } else if(text.equals("all")){
                for(int l = 1; l <= 20; l++){
                    set.add(l);
                }
            } else if(text.equals("empty")){
                set.clear();
            }

        }
    }


    public static void output() throws IOException{
        bw.write("");
        bw.flush();
        bw.close();
    }
}