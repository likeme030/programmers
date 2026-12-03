
import java.util.*;

public class Main {

    public static void main(String[] args) {
        
        // n명의 사람이 원을 이루면서 앉아 있고 
        // 순서대로 k번째 사람을 제거하는 문제
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); //전체사람수
        int k = sc.nextInt(); // 제거할 사람의 순서
        
        // 사람들을 저장할 큐 생성
        Queue<Integer> queue = new ArrayDeque<>();

        // 1번부터 n번까지 큐에 저장
        for (int i = 1; i <= n; i++){
            queue.offer(i);
        }

        // 출력 결과를 저장할 StringBuilder
        StringBuilder sb = new StringBuilder();

        // 출력 형식의 시작 부분
        sb.append("<");

        // 모든 사람이 제거될 때까지 반복
        while(!queue.isEmpty()) {
            
            //k-1명의 사람을 맨 뒤로 이동
            //k번째 사람은 제거하기 때문에 k-1
            for (int i = 0;i < k-1; i++) {
                //맨 앞의 사람을 꺼내서 맨 뒤에 삽입
                queue.offer(queue.poll());
            }

            //k번째 사람을 제거하고 결과에 추가
            sb.append(queue.poll());

            // 아직 남은 사람이 있다면 쉼표와 공백 추가
            if (!queue.isEmpty()){
                sb.append(", ");
            }
        }

        // 출력 형식의 마지막 부분
        sb.append(">");

        // 최종 결과 출력
        System.out.println(sb);

    }
    
}