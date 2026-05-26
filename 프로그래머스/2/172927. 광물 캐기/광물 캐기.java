import java.util.*;
import java.io.*;

class Solution {
    
    static int[] d = {1,5,25};
    static int[] ir = {1,1,5};
    static int[] st = {1,1,1};
    
    public int solution(int[] picks, String[] minerals) {
        
        //미레랄 다 돌면서 5씩. 나눠서 다이아가 가장 많은 것 철이 가장 많은 것 순으로
        
        PriorityQueue<int[]> pq = new PriorityQueue<>( (a,b) ->{
            if(a[0] != b[0]) return b[0]-a[0];
            if(a[1] != b[1]) return b[1]-a[1];
            return b[2]-a[2];
        }); // 0: 다이아 , 1: 철 , 2: 돌
        
        int max = Math.min(minerals.length, (picks[0] + picks[1] + picks[2]) * 5);
        
        for(int i = 0 ; i < max; i+=5){
            
            int diamond = 0;
            int iron = 0;
            int stone = 0;
            for(int j = i; j < i + 5 && j < max; j++){
                if(minerals[j].equals("diamond")){
                    diamond++;
                } else if(minerals[j].equals("iron")){
                    iron++;
                } else if(minerals[j].equals("stone")){
                    stone++;
                }
            }
            pq.add(new int[]{diamond,iron,stone});
        }
        
        int answer = 0;
        while(!pq.isEmpty()){
            int[] node = pq.poll();
            int diamonds = node[0]; //다이아몬드 개수
            int irons = node[1]; // 철 개수
            int stones = node[2]; // 돌 개수
            
            for(int i = 0 ; i < 3; i++){
                if(picks[i] != 0){ //현재 곡괭이가 남아있으면
                    answer += diamonds * d[i];
                    answer += irons * ir[i];
                    answer += stones * st[i];
                    
                    picks[i]--;
                    break;
                }
            }
        }

        return answer;
    }
}