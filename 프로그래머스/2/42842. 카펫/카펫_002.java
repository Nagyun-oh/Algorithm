import java.util.*;

class Solution {
    public int[] solution(int brown, int yellow) {
        
        int total = brown + yellow;
        
        int[] answer = new int[2];
        
        for(int i=3;i<=total;i++){
            
            int y = total/i;
            int x = i;
            
            if((y-2) * (x-2) == yellow){
                answer[0] = y;
                answer[1] = x;
                break;
            }
        }
        
        return answer;
    }
}

/*
요구사항:
- 노란색,갈색으로 색칠된 격자의 개수는 기억하지만, 전체 카펫의 크기는 기억x
- 카펫의 가로 크기, 세로 크기를 순서대로 배열에 담아 return 하시오.

문제조건:
- 8 <= brown <= 5,000
- 1 <= yellow <= 2,000,000
- 카펫의 가로 길이 >= 세로 길이

설계:
- brown + yellow = 전체 격자수 = 카펫 크기 유추 가능
- 테두리 1줄은 갈색이니까 -> (가로-2) * (세로-2) = yellow 의 크기
*/