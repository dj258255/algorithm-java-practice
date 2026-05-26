import java.util.*;
import java.io.*;

class Solution {
    static int[] dr = {-1,1,0,0};
    static int[] dc = {0,0,-1,1};
    static char[][] map;
    static int n,m;
    public int solution(String[] storage, String[] requests) {
        //세로 n, 가로 m
        n = storage.length;
        m = storage[0].length();
        map = new char[n+2][m+2]; //bfs로 돌리려면 +1씩 여유공간 주는게 좋음
        
        for(int i = 0 ; i < n+2; i++){
            for(int j = 0 ; j < m+2; j++){
                if(i==0 || j == 0 || i == n+1 || j == m+1 ){
                    map[i][j] = '.';
                } else{
                    map[i][j] = storage[i-1].charAt(j-1);
                }
                

            }
        }
        
        for(int i = 0 ; i < requests.length; i++){
            char alpha = requests[i].charAt(0); //꺼내야하는 알파벳
            
            if(requests[i].length() == 1){ //지게차
                bfs(1,alpha);
            } else if(requests[i].length() == 2){ //크레인
                bfs(2,alpha);
            }
        }
        
        
        //남은 컨테이너 수 
        int answer = 0;
        
        for(int i = 1 ; i <= n; i++){
            for(int j = 1 ; j <= m; j++){
                if(map[i][j] != '.') answer++;
            }
        }
        return answer;
    }
    
    
    //지게차로 빼기
    public static void bfs(int num , char alpha){

        if(num == 1){
            Queue<int[]> queue = new ArrayDeque<>();
            boolean[][] visited = new boolean[n+2][m+2];
            queue.add(new int[]{0,0});
            visited[0][0] = true;
            
            while(!queue.isEmpty()){
                int[] node = queue.poll();
                int r = node[0];
                int c = node[1];
                for(int d = 0 ; d< 4; d++){
                    int nr = r + dr[d];
                    int nc = c + dc[d];
                    
                    //방문했으면 스킵 
                    if(nr < 0 || nc < 0 || nr >= n+2 || nc >=m+2) continue;
                    if(visited[nr][nc]) continue;
                    //만약에 .이면 추가
                    if(map[nr][nc] =='.'){
                        visited[nr][nc] = true;
                        queue.add(new int[]{nr,nc});
                    } else if(map[nr][nc] == alpha){ //만약 찾는 알파벳이면
                        visited[nr][nc] = true;
                        map[nr][nc] = '.'; //맵 갱신
                    } else { //찾는 알파벳이 아니면
                        continue;
                    }
                    
                }
            }
        } else if (num == 2){
            for(int i = 1; i <= n; i++){
                for(int j = 1 ; j <= m; j++){
                    if(map[i][j] == alpha) map[i][j] ='.';
                }
            }
        }
    }
}