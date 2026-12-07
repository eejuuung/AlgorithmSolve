import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            char val = str.charAt(i);

            if (val == '(')
                stack.push(-1);
            else if (val == '[')
                stack.push(-2);
            else if (val == ')' || val == ']') {
                int open = (val == ')') ? -1 : -2;
                int num = (val == ')') ? 2 : 3;

                if (stack.isEmpty()) {
                    System.out.println(0);
                    return;
                }

                int total = 0;
                while (!stack.isEmpty() && stack.peek() > 0) {
                    total += stack.pop();
                }

                if (stack.isEmpty() || stack.peek() != open) {
                    System.out.println(0);
                    return;
                }
                stack.pop();

                if (total == 0)
                    total = num;
                else
                    total *= num;

                stack.push(total);
            }
        }

        int answer = 0;
        while (!stack.isEmpty()) {
            int num = stack.pop();

            if (num < 0) {
                System.out.println(0);
                return;
            }
            answer += num;
        }
        System.out.println(answer);
    }
}