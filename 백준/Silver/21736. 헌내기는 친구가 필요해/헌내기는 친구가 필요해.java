
import java.util.*;

public class Main {
    // 캠퍼스 n * m 크기. 상하좌우로 이동
    // (x+1, y), (x, y+1) , (x-1, y), (x,y-1)
    // 도연이가 만날 수 있는 사람의 수 
    // O : 빈 공간 , X : 벽, I : 도연, P : 사람 . I는 한 번만 주어짐
    // 2차원 배열에서 dfs를 이용해 탐색

    static int n,m; // 캠퍼스 크기
    static char[][] arr; // 캠퍼스 정보 저장
    static boolean[][] visited; // 방문 여부 확인
    static int count = 0; // 만난 사람 수

    static int[] dx = {-1, 1, 0, 0}; 
    static int[] dy = {0, 0, -1, 1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();

        arr = new char[n][m];
        visited = new boolean[n][m];
        
        int startX = 0;
        int startY = 0;

        // 캠퍼스 정보 저장
        for(int i = 0; i<n; i++){
            String a = sc.next(); // 행마다 새로운 문자열 입력 

            for(int j = 0; j < m; j++){
                arr[i][j] = a.charAt(j);
                    
                //도연이의 시작 좌표 저장
                if(arr[i][j] == 'I') {
                
                    startX = i;
                    startY = j;
                }
            }
        }

        dfs(startX, startY);

        // 탐색 결과 출력
        if(count == 0){
            System.out.println("TT");
        }else {
            System.out.println(count);
        }
    }

    static void dfs(int x, int y){

        // 현재 위치 방문 처리
        visited[x][y] = true;

        // 현재 위치 p라면 count 증가
        if(arr[x][y] == 'P'){
            count++;
        }

        // 상하좌우 탐색
        for(int i = 0; i < 4; i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];
        
        
        // 이동 가능한지 확인
        if(nx <0 || nx >= n || ny < 0|| ny >= m) {
            continue;
        }else if(visited[nx][ny]) {
            continue;
        }else if(arr[nx][ny] == 'X') {
            continue;
        }

        //재귀 호출 
        dfs(nx, ny);
        
        }
    }
}