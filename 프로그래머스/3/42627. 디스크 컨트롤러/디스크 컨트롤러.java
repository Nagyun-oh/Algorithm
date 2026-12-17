import java.util.*;

class Solution {
    
    static class Info {
        int num;
        int reqtime;
        int runtime;
        
        Info(int num,int reqtime,int runtime){
            this.num = num;
            this.reqtime = reqtime;
            this.runtime = runtime;
        }
    }
    
    public int solution(int[][] jobs) {
        
        /* 1 ~ 2 */
        // 요청 시점순으로 작업 정렬 
        Info[] tasks = new Info[jobs.length];
        for(int i =0;i<jobs.length;i++){
            tasks[i] = new Info(i,jobs[i][0],jobs[i][1]);
        }
        
        Arrays.sort(tasks,(a,b) ->{
            return Integer.compare(a.reqtime,b.reqtime);
        });
        
        // 우선 순위에 따른 대기 큐 생성
        PriorityQueue<Info> pq = new PriorityQueue<>((a,b)->{
            
            // 작업의 소요시간이 짧은 것
            if(a.runtime != b.runtime){
                return Integer.compare(a.runtime,b.runtime);
            } 
           
            // 작업의 요청시간이 빠른 것
            if(a.reqtime != b.reqtime){
                return Integer.compare(a.reqtime,b.reqtime);
            }
            
            return Integer.compare(a.num,b.num);

        });
        
        /* 3 ~ 4 */
        // 작업 수행
        int curTime = 0; // 현재 시각 
        int idx = 0; // 시간이 지남에 따라 작업이 들어오는 것을 추적해야함
        int totalTime = 0; // 반환 시간 총합
        
        while(!pq.isEmpty() || idx < tasks.length){
            // 시간 갱신
            if(pq.isEmpty()&& idx < tasks.length){
                curTime = Math.max(curTime,tasks[idx].reqtime); // 갱신된 시각 또는 다음 작업의 시각까지 옮기는게 맞음
            }
            
            // 작업 넣기
            while(idx < tasks.length && tasks[idx].reqtime <= curTime){
                pq.offer(tasks[idx]);
                idx++;
            }
            
            // 작업 수행
            Info work = pq.poll();
            curTime += work.runtime;
            
            // 반환 시간 계산 : 작업 종료 시각 - 요청 시각
            totalTime += curTime - work.reqtime;
        }
        
        return totalTime / jobs.length;
    }
}

