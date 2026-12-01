import java.util.*;

class Solution
{
    public int solution(String s)
    {
       Stack<Character> stack = new Stack<>();
        
        for(int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            
            // 스택이 비어 있는 경우
            if(stack.isEmpty()){
                stack.push(c);
            } else if(stack.peek() == c){
                // 마지막 문자와 현재 문자가 같은 경우
                stack.pop();
            }else{
                 // 마지막 문자와 현재 문자가 다른 경우
                stack.push(c);
            }
        }
           // 모든 문자가 제거되었나?
        if(stack.isEmpty()){
           return 1;
        }else {
           return 0;
        }
    }
}