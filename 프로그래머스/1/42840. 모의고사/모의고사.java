import java.util.*;

class Solution {
    public int[] solution(int[] answers) {
        
        int[] p1 = {1,2,3,4,5};
        int[] p2 = {2,1,2,3,2,4,2,5};
        int[] p3 = {3,3,1,1,2,2,4,4,5,5};
        
        int[] score = new int[3];
        for(int i=0;i<answers.length;i++){
            
            int idx1 = i % 5;
            int idx2 = i % 8;
            int idx3 = i % 10;
            
            if(p1[idx1] == answers[i]){
                score[0]++;
            }
            if(p2[idx2] == answers[i]){
                score[1]++;
            }
            if(p3[idx3] == answers[i]){
                score[2]++;
            }
            
        }
        // 가장 높은 점수 찾기
        int max = Math.max(score[0],Math.max(score[1],score[2]));
        
        // 가장 높은 점수인 경우 리스트에 추가
        List<Integer> result = new ArrayList<>();
        for(int i=0; i<score.length; i++){
            if(score[i] == max){
                result.add(i+1);
            }
        }
        
        // List<Integer> -> int[]
        int[] answer = new int[result.size()];
        for(int i=0;i<result.size();i++){
            answer[i] = result.get(i);
        }
        
        return answer;
    }
}

/*
요구사항:
- 수포자 1,2,3 중 누가 가장 많은 문제를 맞혔는지 찾아서 return
- 가장 높은 점수를 받은 사람이 여럿일 경우, 배열을 오름차순 정렬하여 return

문제조건:
- 1 <= answers.length <= 10,000
- answers[i] = 1,2,3,4,5 중 하나

설계:
- 수포자 1 : [1,2,3,4,5] / index : 0~4
- 수포자 2 : [2,1,2,3,2,4,2,5] / index : 0~7
- 수포자 3 : [3,3,1,1,2,2,4,4,5,5] / index : 0~9

- answers를 순회하며, 각 수포자별로 정답수를 체크
*/