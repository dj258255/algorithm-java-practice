import java.util.*;
import java.io.*;

public class Main{
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    static StringTokenizer st;
    static List<Integer> list;
    public static void main(String[] args) throws IOException{
        input();
        output();
    }

    public static void output() throws IOException{
        bw.flush();
        bw.close();
    }

    public static void input() throws IOException{
        st = new StringTokenizer(br.readLine().trim());
        int T = Integer.parseInt(st.nextToken());
        /**
         * 우선 아무나 한 명을 뽑아 줄의 맨 앞에 세운다. 그리고 그 다음부터는 학생이 한 명씩 줄의 맨 뒤에 서면서 다음 과정을 거친다.
         *
         * 자기 앞에 자기보다 키가 큰 학생이 없다면 그냥 그 자리에 서고 차례가 끝난다.
         * 자기 앞에 자기보다 키가 큰 학생이 한 명 이상 있다면 그중 가장 앞에 있는 학생(A)의 바로 앞에 선다. 이때, A부터 그 뒤의 모든 학생들은 공간을 만들기 위해 한 발씩 뒤로 물러서게 된다.
         */
        for(int test_case = 0; test_case < T; test_case++){
            st = new StringTokenizer(br.readLine().trim());
            int test = Integer.parseInt(st.nextToken());
            int count = 0;
            list = new ArrayList<>();
            for(int i = 0 ; i < 20; i++){
                int num = Integer.parseInt(st.nextToken());
                boolean pos = false;
                for(int j = 0 ; j < list.size(); j++){
                    if(list.get(j) > num){ //자기 앞에 자기보다 키가 큰 학생이 한 명 이상 있을 때
                        list.add(j,num); // 그 학생 바로 앞에섬
                        count += list.size()-j-1; // 몇명이 한 발씩 뒤로 물러섰는지.
                        pos = true;
                        break; // 다음 학생 받기
                    }
                }
                if(!pos){ //만약 학생을 안받았다면
                    list.add(num); //추가
                }

            }


            bw.write("" + test + " " + count);
            bw.newLine();
        }
    }
}