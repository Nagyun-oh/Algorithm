class Solution {
    public int[] solution(int brown, int yellow) {
        
        int total = brown+yellow;
        
        for(int h=3;h*h<=total;h++){
            if(total %h !=0) continue;
            
            int r = total/h;
            
            int value = (h-2)*(r-2);
            if(value == yellow){
                return new int[]{r,h};
            }
        }
        
        return new int[]{};
        
    }
}

/*
- 카펫 크기 = brown + yello
- 테두리 1줄이 갈색이므로, 최소 3x3
- 세로 길이를 증가시키면서, 그에 해당하는 가로 길이에 대해
- (가로-2) * (세로-2) == yellow면 정답

*/