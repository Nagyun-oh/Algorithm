import java.util.*;

class Solution {
    public int solution(String dirs) {
        Set<String> roads = new HashSet<>();
        
        int y =5, x=5;
        
        for(char c : dirs.toCharArray()){
            int ny = y;
            int nx = x;
            
            // 명령어 수행
            switch(c){
                case 'U':
                    ny -=1;
                    break;
                case 'D':
                    ny +=1;
                    break;
                case 'R':
                    nx +=1;
                    break;
                case 'L':
                    nx -=1;
                    break;
            }
            
            if(ny <0 || ny >10 || nx<0 || nx>10)continue;
                  
            roads.add(y+","+x+"->"+ny+","+nx); // A->B 
            roads.add(ny+","+nx+"->"+y+","+x); // B-> A 모두 갱신
            
            // 경로 갱신
            y = ny;
            x = nx;
                 
        }
        
        return roads.size()/2;
    }
}