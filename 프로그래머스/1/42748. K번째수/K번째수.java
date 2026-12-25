import java.util.*;

class Solution {
    public int[] solution(int[] array, int[][] commands) {
            
        // 결과를 담을 리스트
        List<Integer> result = new ArrayList<>();
        
        for(int[] cmd : commands){
            
            // 연산에 사용할 리스트
            List<Integer> list = new ArrayList<>();
            
            // i ,j ,k
            int i = cmd[0]-1;
            int j = cmd[1]-1;
            int k = cmd[2]-1;
            
            // 연산 수행
            for(int z=i; z<=j;z++){
                list.add(array[z]);
            }
            Collections.sort(list);
            
            // k번째 값
            int target = list.get(k);
            result.add(target);
            
            // list 비우기
            
        }
        
        int[] answer = new int[result.size()];
        for(int i=0; i<result.size();i++){
            answer[i] = result.get(i);
        }
        
        return answer;
        
    }
}

/*
요구사항:
- array의 i번째 ~ j번째 숫자까지 자르고 정렬했을 때, k번째에 있는 수 구하기
- array와 [i,j,k]를 원소로 가진 2차원 배열 commands가 매개변수로 주어질 때,
  commands의 모든 원소에 대해 앞서 설명한 연산을 적용했을 때 나온 결과를 배열에 담아 return

조건:
- 1 <= array.length <= 100
- 1 <= array[i] <= 100
- 1 <= commands.length <= 50
- commands[i].length == 3

설계:
- (1) commands[i]를 이용하여 연산 수행
- (2) k번째 수 구하기
- (3) 각 연산별 k번째 수를 담은 배열 return

*/
