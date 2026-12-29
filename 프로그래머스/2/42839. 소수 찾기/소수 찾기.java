import java.util.*;

class Solution {
    
    Set<Integer> set = new HashSet<>();
    
    public int solution(String numbers) {
        
        boolean[] visited = new boolean[numbers.length()];
        int answer = 0;
        
        // 1) 모든 숫자의 경우의 수 생성: DFS
        dfs(numbers,"",visited);
        
        // 2) 소수 판별
        for(int num : set){
            if(isPrime(num)){
                answer++;
            }
        }
        
        return answer;
    }
    
    private void dfs(String numbers,String current,boolean[] visited){
        
        // 현재 숫자 저장
        if(!current.isEmpty()){
            set.add(Integer.parseInt(current));
        }
        
        // 깊이 우선 탐색
        for(int i=0;i<numbers.length();i++){
            if(visited[i])continue;
            
            // 방문 처리
            visited[i] = true;
            
            // 다음 숫자
            dfs(numbers,current+numbers.charAt(i),visited);
            
            // 백트래킹
            visited[i] = false;
        }
        
    }
    
    private boolean isPrime(int num){
     
        if(num < 2) return false;
        
        for(int i=2;i*i<=num;i++){
            if(num %i==0){
                return false;
            }
        }
        return true;
    }
    
}

/*
설계:
- 모든 숫자의 경우의 수 생성: DFS
- 중복제거 : HashSet
- 소수 판별
*/