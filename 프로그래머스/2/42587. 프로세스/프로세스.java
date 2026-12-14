import java.util.*;

class Solution {   
    
    static class info{
        int idx;
        int priority;
        
        info(int idx,int priority){
            this.idx = idx;
            this.priority = priority;
        }
    }
    
    public int solution(int[] priorities, int location) {
        
        // 0) 기본 세팅 :  <인덱스,우선순위값>
        Queue<info> queue = new ArrayDeque<>();
        
        for(int i=0;i<priorities.length;i++){
            queue.offer(new info(i,priorities[i]));
        }
        
        Map<Integer,Integer> map = new HashMap<>(); // <인덱스,몇번째>
        
        // Algorithm
        int order = 0;
        while(!queue.isEmpty()){
            
            // 1) 실행 대기 큐(Queue)에서 대기중인 프로세스 하나를 꺼냅니다.
            info current = queue.poll();
            int idx = current.idx;
            int priority = current.priority;
            
            // 2-1) queue에 우선순위가 더 큰값이 있을 경우 다시 queue에 넣기
            if(haveGreater(queue,priority)){
                queue.offer(new info(idx,priority));
            }
            // 2-2) 없으면 방금 꺼낸 프로세스를 실행
            else {
                order++;
                map.put(idx,order);
            }      
        }
        
        return map.get(location);
    }
    
    private boolean haveGreater(Queue<info> queue,int value){
        for(info cur : queue){
            if(cur.priority > value){
                return true;
            }
        }
        return false;
    }
    
}

/*
1) q.poll()
2-1) queue에서 방금 꺼낸 것보다 큰 우선순위 값을 가진 값이 있으면 방금 꺼낸 값을 다시 queue에 넣음
2-2) 없으면 방금 꺼낸 프로세스를 실행
*) 한번 실행한 프로세스는 다시 queue에 넣지 않고 그대로 종료됨
*/