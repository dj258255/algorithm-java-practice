class Solution {
    int solution(int[][] land) {

        int n = land.length;
        int[][] dp = new int[n][4];
        
        //첫번째 줄만 채우고
        for(int i = 0 ; i < 4; i++){
            dp[0][i] = land[0][i];
        }
        
        
        //1부터 시작
        //현재 밟은 값이 최대여야함 
        for(int i =1; i < n; i++){
            for(int j = 0 ; j < 4; j++){
                int max = 0;
                for(int k = 0 ; k < 4; k++){
                    if(j==k) continue; //이전에 밟았으면 continu;
                    max = Math.max(max,dp[i-1][k]);
                }
                dp[i][j] = max + land[i][j];
            }
        }
        
        int answer = 0;
        for(int i = 0 ; i < 4; i++){
            answer = Math.max(answer,dp[n-1][i]);
        }
        return answer;
    }
}