
import java.util.*;

public class Main {
    // 스택은 후입선출, 큐는 선입선출 
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        // 일반적으로 Java에서 큐 선언하는 방법
        //  Queue<Integer> queue = new LinkedList<>();
        
        // 이번 문제는 맨 뒤 숫자도 확인해야하는데 Queue 인터페이스에는 
        // 맨 뒤 숫자를 확인하는 메서드가 없어
        // 그래서 Deque(덱) 을 사용하자
        Deque<Integer> queue = new ArrayDeque<>();

        //Deque는 앞뒤 양쪽에서 데이터를 넣거나 꺼낼 수 있는 자료구조
        //Deque는 데이터 저장 : offer(X)
        // 데이터 제거 및 반환 poll()
        // peekFirst() 맨앞확인 peekLast() 맨뒤확인

        for(int i = 0; i < N; i++){
            
            String command = sc.next();

            if(command.equals("push")) {
                // 숫자 입력받고 큐에 저장
                int n = sc.nextInt();
                queue.offer(n);

            } else if (command.equals("pop")) {

                // 큐가 비어있는지 확인
                if (queue.isEmpty()) {
                    System.out.println(-1);
                } else {
                    // 맨 앞의 숫자 제거 및 출력
                    System.out.println(queue.poll());
                }
                
            } else if (command.equals("size")){
                //현재 숫자의 개수 출력
                System.out.println(queue.size());

            } else if (command.equals("empty")){
                // 비어있는지 확인
                if(queue.isEmpty()){
                    System.out.println(1);
                }else{
                    System.out.println(0);
                }

            } else if (command.equals("front")) {
               
                if(queue.isEmpty()){
                    System.out.println(-1);
                } else {
                     // 맨 앞의 숫자 출력
                    System.out.println(queue.peekFirst());
                }
            } else if (command.equals("back")) {
                if(queue.isEmpty()){
                    System.out.println(-1);
                } else {
                    // 맨 뒤의 숫자 출력
                    System.out.println(queue.peekLast());
                
                }
            }
        } 
    }
}
