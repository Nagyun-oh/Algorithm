import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
             
        // 1) 작업별로 끝나기까지 남은 일수를 계산하여, 배열 생성
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<speeds.length;i++){
            int restPercent = 100-progresses[i];
            int restDay = (restPercent+speeds[i] - 1) / speeds[i]; // 올림으로 계산해야함
            list.add(restDay);
        }
        
        // 2) 각 배포마다 몇 개의 기능이 배포되는지를 계산
        List<Integer> result = new ArrayList<>(); // 결과 리스트
        int count = 1;
        int ref = list.get(0);
        
        for(int i = 0; i<list.size()-1;i++){    
            
            if(ref >= list.get(i+1)){  
                count++;
            }else {
                result.add(count);      // 결과 리스트에 배포 개수 갱신
                
                ref = list.get(i+1);    // 기준값 변경
                count = 1;             // 기준값 포함하여 초기화
            }
        }
        
        result.add(count); // 마지막 값 넣기
        
        // 3) List<Integer> -> int[]
        int[] answer = new int[result.size()];
        for(int i=0;i<result.size();i++){
            answer[i] = result.get(i);
        }
        
        return answer;
        
    }
}

/*
제한 사항
- progress.length, speeds.length <= 100
- 0 < progress[i] < 100 인 자연수
- 0 < speeds[i] < 100 인 자연수     
- 배포는 하루에 한 번, 하루의 끝에 이루어짐

1) 작업별로 끝나기까지 남은 일수를 계산하여, 배열 생성
2) 각 배포마다 몇 개의 기능이 배포되는지를 계산
*/