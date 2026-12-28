import java.util.*;

class Solution {
    public int solution(int[][] sizes) {
        
        int w = 0;
        int h = 0;
        
        for(int[] size : sizes){
            
            // 가장 긴 변을 가로로, 가장 짧은 변을 세로로 통일
            int weight = Math.max(size[0],size[1]); 
            int height = Math.min(size[0],size[1]);
            
            w = Math.max(w,weight);
            h = Math.max(h,height);
        }
        
        return w*h;
    }
}

/*
요구사항:
- 모든 명함의 가로 길이와 세로 길이를 나타내는 2차원 배열 sizes가 주어짐.
- 모든 명함을 수납할 수 있는 가장 작은 지갑을 만들 때, 지갑의 크기를 return
- 이를 풀기 위해서는 가로,세로 길이를 적절히 바꿔가며, 구해야 함.

문제조건:
- 1 <= sizes.length <= 10,000
- sizes[i] = [w,h] 
- w: 명함의 가로 길이 (1 <= w <= 1,000)
- h: 명함의 세로 길이 (1 <= h <= 1,000)

설계:
일단, sizes의 길이가 최대 10,000 이므로, 
2차원 배열 순회의 시간 복잡도가 최악의 경우 20,000회라 그냥 2차원 배열 순회를 진행하면 됨.
- (1) 명함들을 순회하며, 최소값을 구해야함(가로x세로 값) 
- (2) 순회할 때, 가로와 세로 값을 바꾸면서 진행하면됨.

*/