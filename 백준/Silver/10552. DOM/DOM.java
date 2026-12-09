import java.util.Scanner;

public class Main {

    // 채널 변경 관계를 저장하는 배열
    static int[] graph;

    // 채널 방문 여부를 저장하는 배열
    static boolean[] visited;

    // 채널 변경 횟수
    static int count = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 노인 수 n 입력
        int n = sc.nextInt();

        // 채널 수 m 입력
        int m = sc.nextInt();

        // 초기 채널 p 입력
        int p = sc.nextInt();

        // 기존에 선언한 graph 배열 생성
        graph = new int[m + 1];

        // 기존에 선언한 visited 배열 생성
        visited = new boolean[m + 1];

        // n명의 노인 정보 입력받기
        for (int i = 0; i < n; i++) {

            // 좋아하는 채널
            int a = sc.nextInt();

            // 싫어하는 채널
            int b = sc.nextInt();

            // b번 채널에서 바꿀 다음 채널이
            // 아직 정해지지 않았다면
            if (graph[b] == 0) {

                // b번 채널에서 a번 채널로 변경하도록 저장
                graph[b] = a;
            }
        }

        // 초기 채널 p부터 DFS 시작
        dfs(p);

        // 채널 변경 횟수 출력
        System.out.println(count);
    }

    static void dfs(int node) {

        // 1. 이미 방문한 채널이라면
        // 채널 변경이 무한 반복되는 상황
        if (visited[node] == true) {
            count = -1;
            return;
        }

        // 2. 다음으로 변경할 채널이 없다면
        // 더 이상 채널을 변경하지 않고 종료
        if (graph[node] == 0) {
            return;
        }

        // 3. 현재 채널 방문 처리
        visited[node] = true;

        // 4. 채널 변경 횟수 증가
        count++;

        // 5. 다음 채널로 이동 (재귀 호출)
        dfs(graph[node]);
    }
}