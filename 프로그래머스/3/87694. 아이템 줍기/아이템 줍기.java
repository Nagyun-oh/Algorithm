import java.util.Queue;
import java.util.ArrayDeque;

class Solution {
    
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

    public int solution(int[][] rectangle, int characterX, int characterY, int itemX, int itemY) {
    
        // 이동경로(굵은 선) 판정
        int[][] map = new int[101][101];
        drawMap(map,rectangle);
    
        // 방문 배열 초기화
        boolean[][] visited = new boolean[101][101];
        
        // Queue<y좌표,x좌표,이동수> 초기화 및 초기 좌표 입력
        Queue<info> queue = new ArrayDeque<>();
        queue.offer(new info(characterY*2,characterX*2,0));
        visited[characterY*2][characterX*2] = true;
        
        // 상,하,좌,우 이동 배열
        int[][] direct = {{-1,0},{1,0},{0,-1},{0,1}};
        
        // BFS 순회
        while(!queue.isEmpty()){
            info current = queue.poll();
            int y = current.y;
            int x = current.x;
            int count = current.count;
            
            if(y==itemY*2 && x==itemX*2){
                return count/2;
            }
        
            for(int i=0;i<4;i++){
                int ny = y+direct[i][0];
                int nx = x+direct[i][1];
                
                if(ny<0 || ny>=101 || nx<0 || nx>=101) continue;
                
                if(!visited[ny][nx]&&map[ny][nx] == 1){
                    visited[ny][nx] = true; // 방문 처리
                    queue.offer(new info(ny,nx,count+1)); // 좌표 갱신
                }      
            }
        }
        return 0;
    }
    
    // 굵은 선 판정
    private void drawMap(int[][] map,int[][] rectangle){
        // 1) 모든 직사각형을(테두리+내부) 전부 1로 채우고
        for(int[] r : rectangle){
            int x1 = r[0]*2;
            int y1 = r[1]*2;
            int x2 = r[2]*2;
            int y2 = r[3]*2;
            
            for(int y=y1;y<=y2;y++){
                for(int x=x1;x<=x2;x++){
                    map[y][x] = 1;
                }
            }
        }
        
        // 2) 내부는 0으로 채움
        for(int[] r : rectangle){
            int x1 = r[0]*2;
            int y1 = r[1]*2;
            int x2 = r[2]*2;
            int y2 = r[3]*2;
            
            for(int y=y1+1;y<y2;y++){
                for(int x=x1+1;x<x2;x++){
                    map[y][x] = 0;
                }
            }
            
        }
    }
}


/*
* 다각형의 굵은 선-> 캐릭터의 이동 경로
* 중앙에 빈 공간이 생기는 경우 -> 다각형의 가장 바깥쪽 테두리가 캐릭터의 이동 경로
* 가장 짧은 경로 -> 즉 최단 경로이므로, BFS로 풀이가능
->  굵은 선으로만 이동 가능 + BFS 순회
*/

