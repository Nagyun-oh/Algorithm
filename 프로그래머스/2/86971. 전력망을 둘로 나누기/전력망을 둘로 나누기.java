import java.util.*;

class Solution {
    
    public int solution(int n, int[][] wires) {
        
        int answer = Integer.MAX_VALUE;
        
        // 전선에 대한 정보가 2차원 배열이므로, 인접행렬로 구현
        boolean[][] graph = new boolean[n+1][n+1];
        for(int[] wire : wires){
            int a = wire[0];
            int b = wire[1];
            
            // 무방향 그래프이므로, 양방향 연결
            graph[a][b] = true;
            graph[b][a] = true;
        }
        
        // 전선을 하나씩 끊으며 송전탑 개수의 차이가 가장 작은 것 찾기
        for(int[] wire : wires){
            int a = wire[0];
            int b = wire[1];
            
            // 전선 끊기
            graph[a][b] = false;
            graph[b][a] = false;
            
            // dfs 수행
            boolean[] visited = new boolean[n+1];
            int count = dfs(graph,visited,a);
            
            // 두 전력망이 가지고 있는 송전탑 개수의 차이 갱신
            int diff = Math.abs(n-count-count);
            answer = Math.min(answer,diff);
            
            // 전선 복구
            graph[a][b] = true;
            graph[b][a] = true;
        }
        
        return answer;
        
    }
    
    private int dfs(boolean[][] graph,boolean[] visited,int current){
        
        visited[current] = true; // 방문 처리
        
        int count = 1; // 자기 자신 포함
        
        for(int next = 1; next < graph.length;next++){
            if(graph[current][next] && !visited[next]){
                count += dfs(graph,visited,next);
            }
        }
        
        return count;
    }
    
    
}

/*
요구사항:
- n개의 송전탑(노드)가 전선을 통해 하나의 "트리"형태로 연결되어 있음.
- 이 전선들 중 "하나"를 끊어서 현재의 전력망 네트워크를 2개로 분할
- 이때, 두 전력망이 갖게 되는 송전탑의 개수가 최대한 비슷해야 함.
- 두 전력망이 가지고 있는 송전탑 개수의 차이(절대값)을 return
- n: 송전탑의 개수
- wires: 전선 정보

제한사항:
- 2 <= n <= 100
- wires.length == n-1
- wires[i] = [v1,v2]
- 1 <= v1 < v2 <= n
- 전력망 네트워크가 하나의 트리 형태가 아닌 경우는 입력으로 주어지지 않음

설계:
- DFS + 완전탐색
*/