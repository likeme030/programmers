
import java.util.*;

public class Main {

    // n장의 카드가 있다. 1번부터 n까지의 번호가 붙어있다
    // 1번 카드가 제일 위에, n번 카드가 제일 아래 
    // 젤 위 카드 바닥에 버린다.
    // 젤 위 카드를 젤 아래 카드 밑으로 옮긴다
    // 마지막에 남는 카드는?
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        //이번에는 맨 뒤 값을 직접 확인할 필요가 없으므로
        // Deque 대신 일반 Queue 사용 

        Queue<Integer> queue = new ArrayDeque<>();
        int N = sc.nextInt();

        for(int i = 1; i <= N; i++) {
            queue.offer(i);
        }

        while(queue.size() > 1) {

            // 맨 앞 카드 버리기
            queue.poll(); 

            // 꺼낸 카드를 맨 뒤에 저장
            queue.offer(queue.poll());

        }
        // 마지막 남은 카드 출력
        System.out.println(queue.peek());



    }

}
