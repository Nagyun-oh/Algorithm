import java.util.*;

class Solution {
    public int solution(int[] citations) {
        
        // (1) 오름차순 정렬 [0,1,3,5,6]
        Arrays.sort(citations);
        
        
        int left = 0;
        int right = citations.length-1;
        
        int maxValue = citations[right];
        
        int result = 0;
        
        for(int h=0; h<=maxValue; h++){
            // 카운트
            int small = 0;
            int big = 0;
          
            for(int i=0;i<citations.length;i++){
                if(citations[i] >= h){
                    big++;
                }
                else if(citations[i] <=h){
                    small++;
                }
            }
            
            // 요구사항 만족 시, H-Index 갱신
            if(big >= h && small <=h){
                result = h;
            }
        }
        
        return result;
    }
}

/*
요구사항:
- 어떤 과학자가 발표한 논문 "n"편 중, "h"번 이상 인용된 논문이 "h"편 이상이고
  나머지 논문이 "h"번 이하 인용되었다면 h의 최댓값이 이 과학자의 H-Index 이다.

조건:
- 1 <= citations.length <= 1,000
- 0 <= citations[i] <= 10,000

설계:
- (1) 오름차순 정렬
- (2) 알고리즘
*/