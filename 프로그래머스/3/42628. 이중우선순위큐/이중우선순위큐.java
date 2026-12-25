import java.util.*;

class Solution {
    public int[] solution(String[] operations) {
        
        PriorityQueue<Integer> pq_min = new PriorityQueue<>();
        PriorityQueue<Integer> pq_max = new PriorityQueue<>(Collections.reverseOrder());
        
        for(String cmd : operations){
            
            // 명령어 분리
            String[] temp = cmd.split(" ");
            String command = temp[0];
            int value = Integer.parseInt(temp[1]);
            
            // 명령어 수행
            if(command.equals("I")){
                pq_min.offer(value);    //  -45 45  333
                pq_max.offer(value);    // 333  45 -45  
                
            }else if (command.equals("D")){
                
                if(pq_min.isEmpty()) continue;
                
                // 최댓값 삭제
                if(value ==1){
                    int target = pq_max.poll();
                    pq_min.remove(target);
                }
                // 최솟값 삭제
                else if(value == -1){
                    int target = pq_min.poll();
                    pq_max.remove(target);
                }
            }
        }
        
        // 정답 생성
        int[] answer = new int[2];
        
        if(!pq_max.isEmpty()){
            answer[0] = pq_max.peek();
        }
        
        if(!pq_min.isEmpty()){
            answer[1] = pq_min.peek();
        }
        
        return answer;
        
    }
}

/*

요구사항:
- 이중 우선순위 큐 구현
     I 숫자 : 큐에 주어진 숫자를 삽입
     D 1  : 큐에서 최댓값을 삭제
     D -1 : 큐에서 최솟값을 삭제 
- 모든 연산을 처리한 후 큐가 비어있으면 [0,0] 
- 비어있지 않으면 [최댓값, 최솟값] return

조건:
- 1 <= operations.length <= 1,000,000 
- operations[i] = "명령어 데이터" , 최댓값/최솟값을 삭제하는 연산에서 최댓값/최솟값이 둘 이상인 경우 하나만 삭제
- 빈 큐에 데이터를 삭제하라는 연산이 주어질 경우, 해당 연산은 무시

설계:
- (1) 최소힙과 최대힙을 둘다 쓴다. (한쪽에서 삭제한 데이터를 어떻게 처리할 건지)
- (2) 연산 수행후 결과값 반환
*/