import java.util.*;

class Solution {
    public int solution(int[] scoville, int K) {

        PriorityQueue<Integer> pq = new PriorityQueue<>(); // 최소 힙
        
        for(int s : scoville){
            pq.offer(s);
        }
        

        int count = 0;
        while(pq.peek() < K){
            if(pq.size() < 2){
                return -1;
            }
            
            int mn1 = pq.poll();
            int mn2 = pq.poll();
            
            int mix = mn1 + (mn2 * 2);
            
            pq.offer(mix);
            count++;    
        }
        
        return count;
    }
}