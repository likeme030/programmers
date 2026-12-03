
import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 회전하는 큐
        // n개의 원소가 들어 있는 양방향 순환 큐 
        // 세가지 연산을 할 수 있다
        // 1번 연산 - 맨 앞의 원소를 뽑는다
        // 2번 연산 - 맨 앞의 원소를 맨 뒤로 이동한다
        // 3번 연산 - 맨 뒤의 원소를 맨 앞으로 이동한다

        // 원하는 원소를 순서대로 뽑기 위해 
        // 2번,3번 연산을 최소 몇 번 해야 하는지 구하는 문제 
        
        // 어느 방향으로 돌려야 더 적게 움직일 수 있을까?

        // 목표 숫자의 현재 인덱스를 알아야 하기 때문에 LinkedList를 사용함
        // LinkedList에서는 indexOf()를 사용할 수 있어
        LinkedList<Integer> deque = new LinkedList<>();

        //offerFirst() - 맨 앞에 삽입
        //offerLast() - 맨 뒤에 삽입
        //pollFirst() - 맨 앞 제거 및 반환
        // pollLast() - 맨 뒤 제거 및 반환
        // peekFirst()- 맨 앞 조회
        // indexOf() - 특정 원소의 인덱스 확인
        // size()- 현재 원소 개수
    
        //  n,m 입력 받기
        int n = sc.nextInt();
        int m = sc.nextInt();

        //덱에 1부터 n까지 저장하기
        for(int i = 1; i <= n; i++){
            deque.offerLast(i);
        }

        // 회전 횟수를 저장할 count 선언하기
        int count = 0;

        // 뽑아야 하는 숫자를 하나씩 입력받기
        for(int i = 0; i < m; i++) {
            int t = sc.nextInt();

            // 목표 숫자의 현재 위치 확인
            int index = deque.indexOf(t);
            // 왼쪽과 오른쪽 중 가까운 방향 판단
            int left = index; // 왼쪽 회전 횟수
            int right = deque.size() - index; // 오른쪽 회전 횟수

            if(left <= right){
                // 왼쪽으로 left번 회전 
                for(int j = 0; j < left ; j++) {
                deque.offerLast(deque.pollFirst());
                count++;
            }

            }else {
                // 오른쪽으로 right번 회전
                for(int j = 0; j < right; j++) {
                    deque.offerFirst(deque.pollLast());
                    count++;
                }
            }

            
            // 목표 숫자 제거
            deque.pollFirst();

        }
        // 최종 카운트 출력
        System.out.println(count);
    }
}
