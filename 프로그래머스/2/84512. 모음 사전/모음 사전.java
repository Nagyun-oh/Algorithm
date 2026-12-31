import java.util.*;

class Solution {
    
    int cnt = 0;
    int answer = 0;
    String source = "AEIOU";
    
    public int solution(String word) {
        dfs(word,"",0);
        return answer;
    }
    
    private void dfs(String word,String current,int depth){
        
        if(current.equals(word)) {
            answer = cnt;
            return;
        }
        
        // 최대 길이 제한
        if(depth == 5) return;
        
        // 중복 순열 생성
        for(int i=0;i<source.length();i++){
            cnt++;
            dfs(word,current+source.charAt(i),depth+1);   
            if(answer != 0) return;
        }
        
    }
}

/*
요구사항:
- 사전에 알파벳 모음 'A','E','I','O','U' 만을 사용하여 만들 수 있는 길이 5이하의 모든 단어가 수록되어 있음.
- 사전에서 첫 번째 단어는 'A'이고, 그 다음은 "AA"이며, 마지막 단어는 "UUUUU"
- 단어 하나 word가 매개변수로 주어질 때, 이 단어가 사전에서 몇 번째 단어인지 return하시오.

문제조건:
- 1 <= word <= 5
- word는 'A','E','I','O','U' 로만 이루어져 있음.

설계:
- 중복 순열로 사전을 생성 -> <인덱스,단어>
- 사전에서 word가 몇번째 인덱스인지 찾기

*/