
import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] stack = new int[N];
        int count = 0;

        for(int i = 0; i < N; i++){
            String command = sc.next();

            if(command.equals("push")) {
                int X = sc.nextInt();

                stack[count] = X;

                count++;
            } else if (command.equals("pop")) {
                if(count == 0){
                    System.out.println(-1);
                } else  {
                    System.out.println(stack[count-1]);
                    count--;
                }
            } else if (command.equals("size")) {
                // 현재 스택에 들어있는 정수의 개수 출력 
                System.out.println(count);

                // empty : 스택이 비어 있는지 확인
            
            } else if (command.equals("empty")) {
                if (count == 0){
                    System.out.println(1);
                } else {
                    System.out.println(0);
                }

                //top : 마지막 정수 출력
            } else if (command.equals("top")) {
                if (count == 0){
                    System.out.println(-1);
                } else {
                    System.out.println(stack[count - 1]);
                }
            }
        }

    }
}
