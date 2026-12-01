import java.util.*;

public class Solution {
    public int[] solution(int []arr) {

        Stack<Integer> stack = new Stack<>();
        
        stack.push(arr[0]);
        for(int i = 1; i < arr.length; i++) {
            if(arr[i-1] != arr[i]) {
                 stack.push(arr[i]);
            } 
        }
        
        // 스택 크기만큼 배열 생성 
        int[] answer = new int[stack.size()];
        
        for(int i = 0; i < stack.size(); i++){
            answer[i] = stack.get(i);
        }
        
        return answer;
    }
}