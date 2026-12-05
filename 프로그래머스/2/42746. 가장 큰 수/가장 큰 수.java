import java.util.*;

class Solution {
    public String solution(int[] numbers) {
        List<String> result = new ArrayList<>();
        
        for(int num : numbers){
            result.add(String.valueOf(num));
        }
        
        // b+a > a+b 내림차순 정렬
        Collections.sort(result,(a,b) -> (b+a).compareTo(a+b));
        
        if(result.get(0).equals("0")) return "0";
        
        StringBuilder sb = new StringBuilder();
        for(String str : result){
            sb.append(str);
        }
        
        return sb.toString();
    }
}

/*
    1. 정수배열을 모두 문자열배열로 옮겨줌
    2. 문자열배열요소 a,b 기준 a+b , b+a 를 비교하여 내림차순 정렬해줌
    3. 내림차순 해준 문자열 배열 기준으로 순서대로 더해주면 가장 큰 수가 나옴

*/