import java.util.*;

class Solution {
    public int solution(int[] people, int limit) {
        
        Arrays.sort(people);
        
        int light = 0;  // 현재 가장 가벼운 사람을 가리키는 포인터
        int heavy = people.length-1; // 현재 가장 무거운 사람을 가리키는 포인터
        
        int count = 0;   
        while(light<=heavy){
            
            if(people[light]+people[heavy] <= limit){
                light++; // 가벼운 사람도 같이 타는경우
            }
            heavy--; // 가장 무거운 사람은 어차피 탐
            count++;
        }
        return count;
    }
}

/*
- 1 <= people.length <= 50,000
- 40 <= people[i] <= 240
- 40 <= limit < 240

최대한 적게 사용하는 경우이므로, Greedy 알고리즘을 사용해야함.

- 1) people 배열을 오름차순 정렬
- 2) 최대 2명 탈 수 있으니, 가장 무거운 사람을 일단 태우고 가벼운 사람도 태울 수 있으면 태워야함.
*/