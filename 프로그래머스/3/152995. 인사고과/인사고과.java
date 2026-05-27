import java.util.*;
import java.io.*;


class Solution {
    public int solution(int[][] scores) {
        int wanA = scores[0][0];
        int wanB = scores[0][1];
        int wanSum = wanA + wanB;
        Arrays.sort(scores,(a,b)->{
            if(a[0] == b[0]) return a[1]-b[1];
            return b[0]-a[0];
        });
        
        
        int rank = 1;
        int maxB = 0;
        for(int i = 0 ; i < scores.length; i++){
            int A = scores[i][0];
            int B = scores[i][1];
            
            //둘다 낮으면 인센티브 못받음
            if(B < maxB){
                if(A == wanA && B == wanB) return -1; //완호면..
                continue;
            }
            
            maxB = Math.max(maxB,B);
            
            if(A+B > wanSum){
                rank++;
            }   
        }
        return rank;
    }
}