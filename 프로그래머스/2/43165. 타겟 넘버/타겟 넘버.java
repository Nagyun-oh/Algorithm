import java.util.*;

// +,-로 분기해서 DFS로 풀면 되겠다.
class Solution {

    public int solution(int[] numbers, int target) {
        
        return dfs(numbers,0,0,target);
    }
    
    private int dfs(int[] numbers,int idx,int curValue,int target){
              
        if(idx == numbers.length){
            return curValue == target ? 1:0;
        }
        
        return dfs(numbers,idx+1,curValue+numbers[idx],target)
                + dfs(numbers,idx+1,curValue-numbers[idx],target);
        
    }
}