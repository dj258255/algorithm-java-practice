import java.util.*;
import java.io.*;


class Solution {
    public int solution(int[][] targets) {
        int answer = 0;
        
        Arrays.sort(targets,
                   (a,b) -> a[1]-b[1] //닫히는거 기준으로 정렬
                   );
        //A나라가 발사한 폭격 미사일은 x축에 평행
        
        //돌면서 2 곱함
        int target = -1;
        int n = targets.length;
        for(int i = 0 ; i < n; i++){
            int s = targets[i][0] * 2;
            int e = targets[i][1] * 2;
            
            //s와 e 사이에 target이 있을때만 갱신,  혹은 target이 시작일 때 
            if(s >= target || e <= target || target == -1){
                target = e-1;
                answer++;
            }
            
        }
        
        return answer;
    }
}