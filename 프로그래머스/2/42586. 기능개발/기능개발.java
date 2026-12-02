import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        Queue<Integer> queue = new ArrayDeque<>();
        
        //배포할 때마다 기능의 개수를 저장할 리스트
        ArrayList<Integer> list = new ArrayList<>();
        
        // 각 기능이 완료되기까지 걸리는 일수 계산
        for (int i = 0; i < progresses.length; i++){
            
            // 남은 작업량 계산
            int remain = 100 - progresses[i];
            
            // 남은 작업량을 하루 개발 속도로 나누고 올림
            int days = (int) Math.ceil((double) remain  / speeds[i]);
            
            // 완료까지 걸리는 일수를 큐에 저장
            queue.offer(days);
        }
        
        // 모든 기능이 배포될 때까지 반복
        while (!queue.isEmpty()) {
            //맨 앞 기능을 꺼내서 배포 기준일로 설정
            int day = queue.poll();
            
            //맨 앞 기능은 배포되므로 1부터 시작
            int count = 1;
            
            // 뒤에 있는 기능도 함께 배포할 수 있는지 확인
            // 큐가 비어있지 않고
            // 다음 기능의 완료일이 기준일보다 작거나 같다면 
            while (!queue.isEmpty() && queue.peek() <= day) {
                //함께 배포할 기능을 큐에서 제거
                queue.poll();
                
                //배포할 기능의 개수 증가
                count++;
            }
            
            // 이번에 배포한 기능의 개수를 리스트에 저장
            list.add(count);
        }
        
        // ArrayList를 int 배열로 변환
        int[] answer = new int[list.size()];
        
        for(int i = 0; i < list.size(); i++){
            answer[i] = list.get(i);
        }
        
        return answer;
    }
}