import java.util.*;

class Solution {
    public int solution(int[] nums) {
        
        int maxCount = nums.length/2;
        
        Set<Integer> set = new HashSet<>();
        
        for(int i = 0; i < nums.length; i++) {
            set.add(nums[i]);  
        }
        
        // 원래 배열의 개수 출력
        int typeCount = set.size();
       
        // maxCount와 typeCount 비교학
        if(maxCount>= typeCount) {
            return typeCount;
        }else{
            return maxCount;
        }
        
    }
}