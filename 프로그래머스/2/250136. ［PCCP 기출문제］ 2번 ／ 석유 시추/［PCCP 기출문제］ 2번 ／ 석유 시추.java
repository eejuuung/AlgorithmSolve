import java.io.*;
import java.util.*;
class Solution {
    public class Pair{
        int y;
        int x;
        
        public Pair(int y, int x){
            this.y = y;
            this.x = x;
        }
    }
    
    public int solution(int[][] land) {
        int answer = 0;
        int Y = land.length;
        int X = land[0].length;
        //오,아,왼,위
        int[] dy = {0,1,0,-1};
        int[] dx = {1,0,-1,0};
        int[][] visit = new int[Y][X];
        int[] barrel = new int[Y*X+1];
        int num = 0;
        
        // 석유체크
        for(int i=0; i<Y; i++){
            for(int j=0; j<X; j++){
                if(visit[i][j] == 0 && land[i][j] == 1){
                    Queue<Pair> que = new ArrayDeque<>();
                    que.offer(new Pair(i,j));
                    visit[i][j] = ++num;
                    int count = 1;
                    while(!que.isEmpty()){
                        Pair now = que.poll();
                        
                        for(int k=0; k<4; k++){
                            int fy = now.y + dy[k];
                            int fx = now.x + dx[k];
                            
                            if(fy<0 || fx<0 || fy>= Y || fx>= X ||
                              visit[fy][fx]!=0 || land[fy][fx]==0){
                                continue;
                            }
                            count++;
                            que.offer(new Pair(fy,fx));
                            visit[fy][fx] = num;
                        }
                    }
                    barrel[num] = count;
                }
            }
        }
        
        // 시추관
        int total = num;
        
        for(int j=0; j<X; j++){
            boolean[] check = new boolean[total+1];
            int barrelCount = 0;
            
            for(int i=0; i<Y; i++){
                if(visit[i][j]!=0 && !check[visit[i][j]]){
                    check[visit[i][j]] = true;
                    barrelCount += barrel[visit[i][j]];
                }
            } 
            answer = Math.max(answer,barrelCount);
        }
        
        return answer;
    }
}