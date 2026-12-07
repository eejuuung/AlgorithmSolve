import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer stz = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(stz.nextToken());
        int X = Integer.parseInt(stz.nextToken());
        long[] dp = new long[X + 1];
        dp[0] = 1;

        for (int i = 0; i < N; i++) {
            stz = new StringTokenizer(br.readLine());
            int l = Integer.parseInt(stz.nextToken());
            int c = Integer.parseInt(stz.nextToken());

            long[] prev = dp.clone();

            for (int j = 0; j <= X; j++) {
                dp[j] = 0;
                for (int k = 0; k <= c && j - l * k >= 0; k++) {
                    dp[j] += prev[j - l * k];
                }
            }
        }
        System.out.println(dp[X]);
    }
}