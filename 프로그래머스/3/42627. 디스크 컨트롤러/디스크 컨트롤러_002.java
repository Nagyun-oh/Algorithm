import java.util.*;

class Solution {
    
    static class Info{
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
        
        // 1) 대기 큐 생성
        PriorityQueue<Info> pq = new PriorityQueue<>((a,b) -> {   
            // 소요시간이 짧은 것
            if(a.runtime != b.runtime){
                return Integer.compare(a.runtime,b.runtime);
            }
            
            // 요청 시각이 빠른 것
            if(a.reqtime != b.reqtime){
                return Integer.compare(a.reqtime,b.reqtime);
            }
            
            // 번호가 작은 것
            return Integer.compare(a.num,b.num);
        });
        
        // 요청 시각에 대해 오름차순 정렬 (시간흐름에 따라서 진행되므로)
        Info[] times = new Info[jobs.length];
        for(int i=0;i<jobs.length;i++){
            times[i] = new Info(i,jobs[i][0],jobs[i][1]);
        }
        Arrays.sort(times,(a,b) -> Integer.compare(a.reqtime,b.reqtime));
        
        int idx = 0;
        int time = 0;
        int total = 0;
        
        // 2) 작업 수행하여 각 작업별로 반환시간 구하기
        while(!pq.isEmpty() || idx < jobs.length){
            
            // 요청 시각 순서대로 진행
            if(pq.isEmpty() && idx < jobs.length){
                time = Math.max(time,times[idx].reqtime);
            }
            
            // 현재 진행된 시간에 대해, 요청시간이 더 작은 작업들 대기 큐에 넣어두기 
            // Java에서 인덱스 체크는 무조건 제일 앞에 쓰기
            while(idx < jobs.length && times[idx].reqtime <= time){
                pq.offer(times[idx]);
                idx++;
            }
            
            // 우선순위 높은 거 뽑아서 작업 수행
            Info job = pq.poll(); 
            
            // 종료시각
            int endTime = time + job.runtime; // 현재시각 + 소요시간
            time = endTime; // 현재시각 갱신
            
            total += endTime - job.reqtime; // 반환시간
        }
        
        return total / jobs.length;
        
    }
}

/*
문제조건: 
1. 번호/요청시각/소요시간 (대기큐)
2. 대기 큐가 비어있지 않다면 작업 수행 / 이때, 소요시간이 짧은 것, 요청 시각이 빠른 것, 번호가 작은 것 순으로 우선순위 높음
3. 작업을 한 번 시작하면, 작업을 마칠 때까지 그 작업만 수행
4. 작업을 마치는 시점과 작업 요청이 들어오는 시점이 겹치면, 작업 요청을 먼저 대기 큐에 저장하고 우선순위가 높은 작업을
    대기 큐에서 꺼내서 작업을 수행햐아함.   
 
int[][] jobs
- {jobs[0], jobs[1]} = {작업이 요청되는 시각, 작업의 소요시간}

핵심: 
- 우선순위 큐 사용
- 반환 시간(종료 시각 - 요청 시각) 구해서, 반환 시간의 평균의 정수 부분을 return 

시퀀스:
1) 대기 큐 생성 / 시간 추적용 배열 생성
2) 작업 수행하여 각 작업별로 반환시간 구하기
*/