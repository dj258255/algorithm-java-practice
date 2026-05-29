import java.util.*;
import java.io.*;

class Solution {
    public int solution(String[][] book_time) {
        //사용한 객실은 퇴실 기준으로 10분 청소
        //필요한 최소 객실
        Arrays.sort(book_time, (a,b)->{
            int startA = Integer.parseInt(a[0].substring(0,2)) * 60 + 
                Integer.parseInt(a[0].substring(3,5));
            int startB = Integer.parseInt(b[0].substring(0,2)) * 60 +
                Integer.parseInt(b[0].substring(3,5));
            return startA-startB;
        });
        
        
        
        
        List<int[]> usedRoom = new ArrayList<>();
        int maxSize = 0;
        for(int i = 0 ; i < book_time.length; i++){
            //현재 시간
            int start = Integer.parseInt(book_time[i][0].substring(0,2)) * 60 
                + Integer.parseInt(book_time[i][0].substring(3,5));
            int end = Integer.parseInt(book_time[i][1].substring(0,2)) * 60 
                + Integer.parseInt(book_time[i][1].substring(3,5));
            //사용중인방 보기
            for(int j = 0; j < usedRoom.size(); j++){
                int[] time = usedRoom.get(j); //현재 사용중 방
                int startTime = time[0]; //현재 사용중 방 입실시간
                int endTime = time[1]; //현재 사용중 방 퇴실 시간
                
                //현재 방이 끝나는 시간이 현재 사용하는 유저들보다 전부 앞에 있으면 삭제
                if(endTime + 10 <= start ){
                    usedRoom.remove(j);
                }
            }
            
            usedRoom.add(new int[]{start,end});
            
            
            maxSize = Math.max(maxSize,usedRoom.size());
        }
        
        return maxSize;
    }
}