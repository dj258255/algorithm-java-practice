import java.util.*;
import java.io.*;

class Solution {
    public int solution(String[] want, int[] number, String[] discount) {
        int answer = 0;
        
        int n = discount.length;
        
        for(int i = 0; i <= n-10; i++){
            Map<String,Integer> map = new HashMap<>();
            for(int j = i; j < i+10; j++){
                map.put(discount[j], map.getOrDefault(discount[j],0)+1);
            }
            
            boolean ok = true;
            for(int j = 0; j < want.length; j++){
                if(map.getOrDefault(want[j],0) < number[j]){
                    ok = false;
                    break;
                }
            }
            
            if(ok) answer++;
        }
        return answer;
    }
}