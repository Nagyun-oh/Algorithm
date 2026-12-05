import java.util.*;

// 최단경로 문제 -> BFS
// maps
// 에서 0:벽 , 1: 길
class Solution {
    int[][] direct= {
        {-1,0},
        {1,0},
        {0,-1},
        {0,1}
    };
    
    static class info{
        int y;
        int x;
        int count;
        
        info(int y,int x,int count){
            this.y = y;
            this.x = x;
            this.count = count;
        }
    }
      
    public int solution(int[][] maps) {
        
        int n = maps.length;
        int m = maps[0].length;
        
        boolean[][] visited = new boolean[n][m];
        
        Queue<info> queue = new ArrayDeque<>();
        queue.offer(new info(0,0,1)); // 처음 시작 위치는 1,1
        
        while(!queue.isEmpty()){
            info current = queue.poll();
            int y = current.y;
            int x= current.x;
            int count = current.count;
            
            if(y== n-1 && x== m-1){
                return count;
            }
            
            for(int i=0;i<4;i++){
                int ny = y+ direct[i][0];
                int nx = x+ direct[i][1];
                
                if(ny<0 || ny>=n || nx<0 || nx>=m) continue; // 경계 체크
                
                if(!visited[ny][nx] && maps[ny][nx]==1){
                    visited[ny][nx] = true;
                    queue.offer(new info(ny,nx,count+1));
                }
                
            }             
        }
    
        return -1; // 상대 팀 진영에 도착할 수 없는 경우
    }
}