import java.util.*;
import java.io.*;

class Solution {
    static int row;
    static int col;
    static int[] dr = {1,-1,0,0};
    static int[] dc = {0,0,-1,1};

    public int solution(String[] maps) {
        row = maps.length;
        col = maps[0].length();
        char[][] map = new char[row][col];

        int sc = 0;
        int sr = 0;
        int lr = 0;
        int lc = 0;
        for(int i = 0 ; i < maps.length; i++){
            for(int j = 0 ; j < maps[0].length(); j++){
                map[i][j] = maps[i].charAt(j);
                if(maps[i].charAt(j) == 'S'){
                    sr = i;
                    sc = j;
                } else if(maps[i].charAt(j) == 'L'){
                    lr = i;
                    lc = j;
                }
            }
        }
        int answer = bfs(map,sr,sc,lr,lc);

        //출발 -> 레버 -> 문
        //레버 안당겨도 문 지나갈 수 있음

        return answer;
    }

    public static int bfs(char[][] maps, int SR, int SC , int LR, int LC){
        boolean[][] visited = new boolean[row][col];
        Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{SR,SC,0});
        visited[SR][SC] = true;
        boolean lever = false; //레버 안당김
        while(!queue.isEmpty()){
            int[] node = queue.poll();
            int r = node[0];
            int c = node[1];
            int count = node[2];

            for(int d = 0; d< 4; d++){
                int nr = r + dr[d];
                int nc = c + dc[d];

                if(nr < 0 || nc < 0 || nr >= row || nc >= col) continue;
                if(visited[nr][nc]) continue;
                if(maps[nr][nc] == 'X') continue;
                else if(maps[nr][nc] == 'L' && !lever){
                    lever= true;
                    queue.clear(); //큐 다 날림
                    queue.add(new int[]{nr,nc,count+1});
                    visited = new boolean[row][col]; //초기화
                    visited[nr][nc] = true;
                    break;
                }else if(maps[nr][nc] == 'E' && lever){
                    return count+1;
                }

                queue.add(new int[]{nr,nc,count+1});
                visited[nr][nc] = true;

            }
        }



        return -1;
    }
}
