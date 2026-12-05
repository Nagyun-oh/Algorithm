import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {

        int[] workDays = new int[progresses.length];
        
        for(int i=0;i<speeds.length;i++){
            int restTime = 100-progresses[i];
            workDays[i] = (restTime+speeds[i]-1)/speeds[i]; // [7,3,9] , [5,10,1,1,20,1]
        }
        
        int count = 1;
        int prevWork = workDays[0];
        
        List<Integer> result = new ArrayList<>();
        
        for(int i=1;i<workDays.length;i++){
            
            if(workDays[i] <= prevWork){
                count++;
            }else {
                prevWork = workDays[i]; // prevWork = 10 -> 20
                result.add(count);
                count = 1;
              
            }
        }   
        
        result.add(count);
        
        int[] answer = new int[result.size()];
        for(int i=0;i<result.size();i++){
            answer[i] = result.get(i);
        }
        
        
        return answer;
    }
    

}