import java.util.*;
import java.io.*;
class Solution {
    public int[] solution(int n, int s) {
        if(n > s) return new int[]{-1};
        int base = s/n;
        int[] answer = new int[n];
        Arrays.fill(answer,base);
        
        //s % n 만큼 +1
        int sum = s%n;
        for(int i =0; i < sum; i++){
            answer[n-i-1] += 1;
        }
        
        return answer;
    }
}