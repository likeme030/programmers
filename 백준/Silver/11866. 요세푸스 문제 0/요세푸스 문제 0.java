
import java.util.*;

public class Main {

    // 1번부터 N번까지 N명의 사람이 원을 이루면서 앉아있고
    // 양의 정수가 주어진다
    // 순서대로 K번째 사람을 제거한다 
    // N명의 사람이 모두 제거될 때까지 계속된다

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();//전체 사람 수
        int K = sc.nextInt(); //제거할 사람의 순서

        Queue<Integer> queue = new ArrayDeque<>();

        // 1번부터 n번까지 큐에 저장
        for (int i = 1; i <= N; i++){
            queue.offer(i);
        }

        StringBuilder sb = new StringBuilder();
        sb.append("<");

        // 2. 모든 사람이 제거될 때까지 반복
        while (!queue.isEmpty()){
            // K-1명의 사람을 맨 뒤로 이동
            // k번째 사람을 제거하기 위해
            // 그 앞에 있는 사람들은 제거하지 않고 뒤로 보냄
            for (int i = 0; i < K - 1; i++){
                queue.offer(queue.poll());
            }

            // k번쨰 사람을 제거하고 결과에 저장
            sb.append(queue.poll());
            

            // 아직 사람이 남아 있다면 쉼표 추가
            // 마지막 숫자 뒤에는 쉼표 없어야 함
            if (!queue.isEmpty()){
                sb.append(", ");
            }
        }
        // 출력 형식 완성
        sb.append(">");
        System.out.println(sb);
        

    }

}
