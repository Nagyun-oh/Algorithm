import java.util.*;

class Solution {
    public int solution(int k, int[][] dungeons) {
        
        boolean[] visited = new boolean[dungeons.length];
        
        return dfs(dungeons,visited,k);
    }
    
    private int dfs(int[][] dungeons,boolean[] visited,int k){
        
        int max = 0;
        for(int i=0;i<dungeons.length;i++){
            
            if(!visited[i] && k >= dungeons[i][0]){
                
                // 방문 처리
                visited[i] = true;

                // DFS
                int count = dfs(dungeons,visited,k-dungeons[i][1]) + 1;
                max = Math.max(max,count);
                
                // 백트래킹
                visited[i] = false;
            }
            
        }
        
        return max;
    }
}

/*
요구사항:
- 하루에 한 번씩 탐험할 수 있는 던전이 여러 개 있는데, 한 유저가 오늘 이 던전들을 최대한 많이 탐험하려 합니다.
- 유저의 현재 피로도 k와 각 던전별 "최소 필요 피로도", "소모 피로도"가 담긴 2차원 배열 dungeons가 매개변수로 주어질 때
- 유저가 탐험할 수 있는 최대 던전 수를 return 하시오.


제한사항:
- 1 <= k <= 5,000
- 1 <= dungeons.length <= 8 , dungeons[i].length == 2
- { dungeons[0],dungeons[1] } = {"최소 필요 피로도","소모 피로도"}
- dungeons[0] >= dungeons[1]
- 서로 다른 던전의 dungeons[i] 의 구성이 같을 수 있음.

설계:
- 완전 탐색
- DFS를 사용하여, 모든 경우의 수 탐색
- 탐험할 수 있는 최대 던전 수 찾기

*/