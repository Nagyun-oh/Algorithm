import java.util.*;

class Solution {
    public String solution(String[] participant, String[] completion) {
        
        String answer = "";
        
        Map<String,Integer> map = new HashMap<>();
        
        // 1) participant 배열을 사용하여 <참가자 이름,인원수> 로 HashMap을 만든다.
        for(String s : participant){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        
        // 2) completion 배열을 순회하여 해당 참가자 이름이 있으면 HashMap에서 참가자 이름에 대한 인원 수를 줄인다.
        for(String s : completion){
            map.put(s,map.getOrDefault(s,0)-1);
        }
        
        // 3) HashMap을 순회 했을 떄, value값이 1이상이면 완주하지 못한 선수이다.
        for(String key : map.keySet()){
            if(map.get(key) >=1) {
                answer = key;
            }
        }
        
        return answer;
        
    }
}

/*
- 1 <= participant.length <= 100,000
- completion의 길이는 participant의 길이보다 1작음
- 참가자의 이름은 1<=  <=20 의 알파벳 소문자로 구성됨.
- 참가자 중에는 동명이인 존재

일단 HashMap을 쓰는게 맞는 것 같은데 ->
1) participant 배열을 사용하여 <참가자 이름,인원수> 로 HashMap을 만든다.
2) completion 배열을 순회하여 해당 참가자 이름이 있으면 HashMap에서 참가자 이름에 대한 인원 수를 줄인다.
3) HashMap을 순회 했을 떄, value값이 1이상이면 완주하지 못한 선수이다.

*/