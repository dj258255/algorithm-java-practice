import java.util.*;
import java.io.*;


class Solution {
    public int[] solution(long begin, long end) {
        //n일때 첫번째 블록 n*2 , n*3..
        //블록은 1이 적힌 블록부터 1씩 증가
        //예를들어 1이 적힌 블록은 2,3,4,5,...인 위치에 우선설치
        //2가 적힌 블록은 4,6,8,10,...인 위치에 설치
        //3이 적힌 블록은 6,9,12 ...
        
        
        
        //짝수는 2로 나누면 됌. 예를들면 10은 5 그리고 8은 4
        
        int[] answer = new int[(int)(end - begin + 1)];
        for (long x = begin; x <= end; x++) {
            int idx = (int)(x - begin);

            if (x == 1) {
                answer[idx] = 0;
                continue;
            }

            int value = 1;

            for (long d = 2; d * d <= x; d++) {
                if (x % d == 0) {
                    long candidate = x / d;

                    if (candidate <= 10_000_000) {
                        value = (int) candidate;
                        break;
                    }

                    value = (int) d;
                }
            }

            answer[idx] = value;
        }
        return answer;
    }
}