import java.util.*;

class Solution {
    public String solution(String[] participant, String[] completion) {
        
        Scanner sc = new Scanner(System.in);
        
        //String은 참가자 이름, Integer는 참가자 수 
        HashMap<String, Integer> map = new HashMap<>();
        
        for(int i = 0; i < participant.length; i++) {
            
            String name = participant[i];
            
            //처음 등장한 이름이면 1 
            // 이미 존재하는 이름이면 기존 인원수 + 1
            map.put(name, map.getOrDefault(name, 0) + 1);
        }
        
        // 완주자 배열을 순회하면서 인원수 감소
        for (int i = 0; i < completion.length; i++) {
            String name = completion[i];
            
            // 해당 이름의 기존 인원수에서 1을 빼고 다시 저장
            map.put(name, map.get(name) - 1);
        }
        
        //HashMap에 저장된 모든 이름(Key)를 순회
        for (String key : map.keySet()){
            
            //인원수가 0이 아니라면 완주하지 못한 선수
            if (map.get(key) != 0) {
                //완주하지 못한 선수 이름 반환
                return key;
            }
        }
        
        return "";     
    }
}