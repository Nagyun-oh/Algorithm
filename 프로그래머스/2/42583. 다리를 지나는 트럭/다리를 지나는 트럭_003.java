import java.util.*;

class Solution {
    public int solution(int bridge_length, int weight, int[] truck_weights) {
        
        /* (1) 다리 Queue 생성, 대기 트럭 Queue 생성 */
        
        // 다리 큐
        // 길이가 bridge_length인 다리를 시뮬레이션하기 위해, 0으로 채우기
        Queue<Integer> bridge = new ArrayDeque<>();      
        for(int i=0;i<bridge_length;i++){
            bridge.offer(0);
        }
        
        // 대기 트럭 큐 
        // 트럭 무게들 다 넣어두기
        Queue<Integer> readyTrucks = new ArrayDeque<>(); 
        for(int truck : truck_weights){
            readyTrucks.offer(truck);
        }
        
        /* (2) 다리 건너기 수행 */
        int time = 0;
        int curWeight = 0;
        
        while(!readyTrucks.isEmpty() || curWeight > 0 ){   
            // 다리 무게 갱신
            curWeight -= bridge.poll(); 
            time++; 
            
            // 다리 위에 올릴 수 있을 때까지 올리기
            if(!readyTrucks.isEmpty()&&curWeight + readyTrucks.peek() <= weight){    
                // 다음 트럭
                int truck = readyTrucks.poll();
                // 다리 상태 갱신
                bridge.offer(truck); 
                curWeight +=truck;      
            }else {
                bridge.offer(0);
            }
            
        }
        
        return time; 
    }
}

/*
요구사항:
- 트럭 여러대가 다리를 "정해진 순으로"을 건넘.
- 모든 트럭이 다리를 건너려면 "최소 몇초"가 걸리는지.
- 다리에는 "최대 bridge_length대" 올라갈 수 있고, 다리는 "weight 이하까지의 무게"를 견딜 수 있음

제약:
- 1 <= bridge_length <= 10,000
- 1 <= weight <= 10,000
- 1 <= truck_weights <= 10,000

설계:
- (1) 다리 Queue 생성
- (2) 다리 건너기 수행하며, 몇초가 걸리는지 계산
*/