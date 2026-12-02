import java.util.*;

class Solution {

    public int solution(int[] priorities, int location) {

        // 기존 인덱스와 우선순위를 함께 저장할 큐
        Queue<int[]> queue = new ArrayDeque<>();

        // 모든 프로세스를 큐에 저장
        for (int i = 0; i < priorities.length; i++) {
            queue.offer(new int[]{i, priorities[i]});
        }

        // 실행된 프로세스의 개수
        int count = 0;

        // 큐에 프로세스가 남아 있는 동안 반복
        while (!queue.isEmpty()) {

            // 맨 앞 프로세스 꺼내기
            int[] current = queue.poll();

            // 더 높은 우선순위가 있는지 판단
            boolean hasHigher = false;

            // 큐에 남아 있는 프로세스 전체 탐색
            for (int[] process : queue) {

                // 현재 프로세스보다 우선순위가 높다면
                if (process[1] > current[1]) {
                    hasHigher = true;
                    break;
                }
            }

            // 더 높은 우선순위가 있다면
            if (hasHigher) {

                // 현재 프로세스를 맨 뒤로 이동
                queue.offer(current);

            } else {

                // 현재 프로세스 실행
                count++;

                // 찾고 있는 프로세스라면
                if (current[0] == location) {

                    // 실행 순서 반환
                    return count;
                }
            }
        }

        return count;
    }
}