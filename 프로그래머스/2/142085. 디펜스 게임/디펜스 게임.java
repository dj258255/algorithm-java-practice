import java.util.*;
import java.io.*;

class Solution {
    public int solution(int n, int k, int[] enemy) {

        //병사중 enemy[i]명 만큼 소모하여 enemy[i]마리 적을 막음
        //남은 병사의 수보다 현재 라운드의 적의 수가 더 많으면 게임종료
        //무적권최대 k번
        //몇라운드까지 버틸 수 있는지 return
        
        int left = 0;
        int right = enemy.length+1;
        while(left < right){
            int mid = (left+right)/2;
            
            //현재 라운드는 mid
            if(can(enemy,k,n,mid)){ //가능하면 (그니까 사람수가 감당가능하면 ) 
                left = mid + 1;
            } else{ //불가능하면 (사람수가 감당불가라면))
                right = mid;
            }
            
        }
        
        
        return left-1;
    }
    
    
    public static boolean can(int[] enemy, int k , int n , int mid){
        int[] round = Arrays.copyOfRange(enemy,0,mid); //시작 0부터 mid까지
        Arrays.sort(round);
        //무적권 제외
        for(int i = 0 ; i < round.length-k; i++){
            //n이 현재 병사
            n -= round[i];
            if(n < 0){
                return false; //불가 (사람수 감당불가)
            }
        }
        
        return true;//가능. (감당가능))
    }
}