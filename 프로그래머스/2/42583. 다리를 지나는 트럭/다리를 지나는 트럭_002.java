import java.util.*;

class Solution {
    public int solution(int bridge_length, int weight, int[] truck_weights) {
        Queue<Integer> waitTruck = new ArrayDeque<>();
        Queue<Integer> bridge = new ArrayDeque<>();
        
        // 1) 대기트럭에 트럭들 모두 넣기
        for(int truck : truck_weights){
            waitTruck.offer(truck);
        }
        
        // 다리길이만큼 다리를 0으로 채우기
        for(int i=0;i<bridge_length;i++){
            bridge.offer(0);
        }
        
        int time = 0;           // 경과 시간
        int curWeight = 0;      // 현재 다리 위의 무게
        
        // 2) 모든 트럭이 다리를 지나가는데 걸리는 시간 구하기
        while(!waitTruck.isEmpty() || curWeight >0 ){
            
            // 1) 시간 진행
            time++;
            
            // 2) 다리 위 -> 다리 밖
            curWeight -= bridge.poll();
            
            // 3) 대기 트럭 -> 다리 위 
            if(!waitTruck.isEmpty() && curWeight + waitTruck.peek() <= weight){
                int truck = waitTruck.poll();
                
                // 다리 위 상태 갱신
                bridge.offer(truck);
                curWeight += truck;
            }else {
                bridge.offer(0);
            }
        }
        
        return time;
        
    }
}

/*
문제조건:
- 모든 트럭이 다리를 건너려면 최소 몇 초가 걸리는지 구해야함.
- 다리에는 트럭이 최대 bridge_length대 , 다리는 weight 이하까지의 무게를 견딜 수 있음.
- 트럭은 주어진 순서대로 건넘

핵심:
- 대기트럭 : Queue 
- 다리를 건너는 트럭: Queue

시퀀스:
1) 대기트럭에 트럭들 모두 넣기
2) 모든 트럭이 다리를 지나가는데 걸리는 시간 구하기
*/