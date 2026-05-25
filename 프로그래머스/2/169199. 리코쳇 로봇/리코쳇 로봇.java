import java.util.*;
import java.io.*;

class Solution {
    static int[] dr = {-1,1,0,0};
    static int[] dc = {0,0,-1,1};
    
    static int N;
    static int M;
    public int solution(String[] board) {
        N = board.length;
        M = board[0].length();
        int answer = bfs(board);
        return answer;
    }
    
    public int bfs(String[] board){
        boolean[][] visited = new boolean[N][M];
        Queue<int[]> queue = new ArrayDeque<>();
        
        for(int i = 0; i < N; i++){
            for(int j = 0 ; j < M; j++){
                if(board[i].charAt(j) == 'R') {
                    queue.add(new int[]{i,j,0});
                    visited[i][j] = true;
                }
            }
        }
        
        while(!queue.isEmpty()){
            int[] node = queue.poll();
            int cR = node[0]; //현재 위치
            int cC = node[1]; //현재 위치
            int cn = node[2]; //이 위치까지 오는데 걸린 이동횟수
            
            if(board[cR].charAt(cC) == 'G') return cn;
            for(int d = 0 ; d < 4; d++){
                int nr = cR; 
                int nc = cC;
                while(true){
                    //1칸 전진
                    int nextR = nr + dr[d];
                    int nextC = nc + dc[d];
                    
                    //만약 1칸 전진했는데 D거나 가장자리 넘어가면
                    if(nextR < 0 || nextC < 0 || nextR >= N || nextC >= M || board[nextR].charAt(nextC) =='D'){
                        break;
                    }
                    
                    nr = nextR;
                    nc = nextC;
                }
                
                if(!visited[nr][nc]) {
                    visited[nr][nc] = true;
                    queue.add(new int[]{nr,nc,cn+1});
                }
            }
        }
        
        return -1;
    }
    
}