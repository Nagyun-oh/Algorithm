import java.util.*;

class Solution {
    public String solution(int[] numbers) {
        
        String[] strs = new String[numbers.length];
        for(int i=0; i<numbers.length; i++){
            strs[i] = String.valueOf(numbers[i]); // String -> int
        }
        
        Arrays.sort(strs,(a,b)->{
          return (b+a).compareTo(a+b);
        });
        
        // 예외처리
        if(strs[0].equals("0")) return "0";
        
        StringBuilder sb = new StringBuilder();
        for(String str : strs){
            sb.append(str);
        }
        
        String result = sb.toString();
        return result;
    }
}
