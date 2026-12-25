import java.util.*;

class Solution {
    public int[] solution(String[] operations) {
        TreeMap<Integer,Integer> map = new TreeMap<>();
        
        for(String command : operations){
            
            // 명령어 추출
            String[] temp = command.split(" ");
            String comd = temp[0];
            int value = Integer.parseInt(temp[1]);
            
            // 삽입
            if(comd.equals("I")){
                map.put(value,map.getOrDefault(value,0)+1);    
                
            }else if(comd.equals("D")){
                // 우선수위 큐가 비어있을 경우 최댓값 삭제 연산 무시
                if(map.isEmpty()) continue;
                
                int target = (value == 1) ? map.lastKey() : map.firstKey();
               
                if(map.get(target) == 1){
                    map.remove(target);
                }else {
                    map.put(target,map.get(target)-1);
                }
            }
        }
        
        int[] answer = new int[2];
        if(!map.isEmpty()){
            answer[0] = map.lastKey();
            answer[1] = map.firstKey();
        }
        
        return answer;
    }
}

// TreeMap은 값을 넣어도 계속 정렬된 상태로 유지 가능