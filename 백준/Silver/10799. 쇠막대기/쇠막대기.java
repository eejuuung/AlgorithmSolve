import java.io.*;

public class Main {

    public static void main(String[] args) throws Exception {
        int total = 0;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();

        int now = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '(') {
                now++;
            } else {
                if (str.charAt(i - 1) == '(') { //컷
                    now--;
                    total += now;
                    continue;
                }
                now--;
                total++;
            }
        }   
        System.out.println(total);
    }
}