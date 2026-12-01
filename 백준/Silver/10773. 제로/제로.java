
import java.util.*;


public class Main {

    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int k = sc.nextInt();
        Stack<Integer> stack = new Stack<>();

        for(int i = 0; i < k; i++){

            int a = sc.nextInt();

            if(a == 0){
                //pop : 마지막 숫자 제거
                stack.pop();

            }else {
                // push : 숫자 저장
                stack.push(a);
            }
        }

        // 스택에 남아 있는 숫자의 합 구하기
        int sum = 0;

        for (int i = 0; i < stack.size(); i++){
            sum += stack.get(i);
        }

        System.out.println(sum);

    }

}
