import java.util.*;

class Solution {
    public int solution(int[] nums) {
        
        List<Integer> list = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        
        // 1) HashSet에 nums의 배열요소를 모두 저장한다.
        for(int val : nums){
            set.add(val);       // Set 은 add
        }
        
        // 2) nums.length/2 만큼만 반복하여 포켓몬을 고른다.
        int N = nums.length / 2;
        
        //if(set.size() >= N) return N;
        // else return set.size();
        
        return Math.min(set.size(), N);
    }
}

/*
- N마리 폰켓몬 중에서 N/2 마리 가져가라.
- 같은 번호면, 같은 종류의 폰켓몬
-> N마리의 폰켓몬의 종류 번호가 담긴 배열 nums가 주어질 때, N/2 마리의 폰켓몬을 선택하는 방법 중
    가장 많은 종류의 폰켓몬을 선택하는 방법을 찾아서,
        그떄의 폰켓몬 종류 번호의 개수를 return

- 1<= nums.length <= 10,000 인 짝수
- 1<= nums[i] <= 200,000 이하의 자연수

1) HashSet에 nums의 배열요소를 모두 저장한다.
2) nums.length/2 만큼만 반복하여 포켓몬을 고른다.

*/