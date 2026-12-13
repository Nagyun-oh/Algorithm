import java.util.*;

class Solution {
    public int[] solution(String[] genres, int[] plays) {
        
        HashMap<String,Integer> map1 = new HashMap<>();          // 장르 별 정렬
        HashMap<String,List<Integer>> map2 = new HashMap<>();    // 장르 내 정렬
        
        /* 1) 장르 별 정렬 */   
        // 우선 map1,map2 에 값 채우기
        for(int i=0;i<genres.length;i++){
            String key = genres[i];
            map1.put(key,map1.getOrDefault(key,0)+plays[i]);
            
            map2.putIfAbsent(key,new ArrayList<>()); // 키 값에 해당하는 리스트 생성
            map2.get(key).add(i);
        }
        
        // 총 재생횟수별 장르 내림차순 리스트
        List<String> list1 = new ArrayList<>(map1.keySet());
        list1.sort((a,b) -> Integer.compare(map1.get(b),map1.get(a)));
        
        // 장르 내 정렬 및 노래 담기
        List<Integer> result = new ArrayList<>();
        for(String genre : list1){
            String key = genre;
            
            map2.get(key).sort((a,b)->{
                if(plays[a] != plays[b]){
                    return Integer.compare(plays[b],plays[a]);
                }else return Integer.compare(a,b);
            });
            
            List<Integer> list = map2.get(key);
            
            for(int i=0;i<Math.min(2,list.size());i++){
                int value = list.get(i);
                result.add(value);
            }
            
        }
        
        // List -> int[]
        int[] answer = new int[result.size()];
        for(int i=0;i<result.size();i++){
            answer[i] = result.get(i);
        }
        
        return answer;
    }
}

/*
1) 장르 별 정렬
    - 속한 노래가 많이 재생된 장르별로 정렬 <장르, 재생 횟수>
2) 장르 내 정렬
    - 장르 내에서 많이 재생된 노래순으로 정렬 <장르,노래 리스트>
    - 재생 횟수가 같은 경우, 고유 번호(인덱스)가 낮은 노래를 먼저 수록    
*/