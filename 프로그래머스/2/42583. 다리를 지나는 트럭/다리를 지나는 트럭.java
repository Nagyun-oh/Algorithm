import java.util.*;

class Solution {
    public int solution(int bridge_length, int weight, int[] truck_weights) {
        
        // 대기 트럭 Queue와 다리 위의 트럭 Queue
        Queue<Integer> readyTrucks = new ArrayDeque<>();
        Queue<Integer> onBridge = new ArrayDeque<>(); 
        for(int truck : truck_weights){
            readyTrucks.offer(truck);
        }
  
        // 다리의 모든 칸을 빈자리로 초기화 
        // 출구,...0,0,0,,....입구
        for(int i=0;i<bridge_length;i++){
            onBridge.offer(0);
        }
        
        int total_weight = 0;
        int time = 0;
        
        while(!readyTrucks.isEmpty() || total_weight >0 ){
            time++;
            
            // 1. 출구 쪽 한 칸 제거: 트럭이면 다리에서 내려감
            total_weight -=onBridge.poll();
            
            // 2. 다음 트럭이 올라갈 수 있는지 확인
            if(!readyTrucks.isEmpty() 
              && total_weight+readyTrucks.peek() <= weight){
                
                int truck = readyTrucks.poll();
                onBridge.offer(truck);
                total_weight +=truck;
            }else {
                // 트럭이 못 올라가면 빈 자리 추가
                onBridge.offer(0);
            }
        }
        
        return time;
        
    }
}

/*
// 모든 트럭이 다리를 건너려면, 최소 몇초가 걸리는지 구해야한다. //

조건: 
- 다리에는 트럭이 최대 bridge_length대 올라갈 수 있고, 다리는 weight 이하까지의 무게를 견딜 수 있음
    > 단, 다리에 완전히 오르지 않은 트럭의 무게는 무시    
    
bridge_length:
- 다리에 트럭이 올라갈 수 있는 트럭 수 
- 1<= bridge_length.length <=10,000

weight:
- 다리가 견딜 수 있는 무게
- 1<= weight.length <= 10,000

truck_weights:
- 트럭 별 무게
- 1<= truck_weights.length <= 10,000
- 1<= truck_weights[i] <= weigth (당연한거)

다리를 정해진 순으로 건너므로 그대로 사용
- (1) 대기 트럭 Queue를 생성
- (2) 조건에 맞게 트럭을 순차적으로 건넘
- (3) 경과 시간 계산
*/