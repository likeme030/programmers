
import java.util.*;

public class Main {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();
        for(int t = 0; t < T; t++) {

            String a = sc.next();
            Stack<Character> stack = new Stack<>();
            boolean isValid = true;

            for(int i = 0; i <a.length(); i++){

                char c = a.charAt(i);

                if( c == '(') {
                    stack.push(c);
                } else {
                    if(stack.isEmpty()) {
                        isValid = false;
                        break;
                    }else {
                        stack.pop();
                    }
                }
            }
            if(stack.isEmpty() && isValid == true) {
                System.out.println("YES");
            } else {
                System.out.println("NO");

            }
        }

    }
}
