import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        Queue<Integer> que = new ArrayDeque<>();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringBuilder sb = new StringBuilder();

        int num = Integer.parseInt(br.readLine());
        int back = 0;
        for (int i = 0; i < num; i++) {
            StringTokenizer stz = new StringTokenizer(br.readLine());
            String str = stz.nextToken();
            int val = 0;

            switch (str) {
                case "push":
                    val = Integer.parseInt(stz.nextToken());
                    que.offer(val);
                    back = val;
                    break;

                case "pop":
                    val = que.isEmpty() ? -1 : que.poll();
                    sb.append(val).append("\n");
                    break;

                case "size":
                    sb.append(que.size()).append("\n");
                    break;

                case "empty":
                    val = que.isEmpty() ? 1 : 0;
                    sb.append(val).append("\n");
                    break;

                case "front":
                    val = que.isEmpty() ? -1 : que.peek();
                    sb.append(val).append("\n");
                    break;

                case "back":
                    val = que.isEmpty() ? -1 : back;
                    sb.append(val).append("\n");
                    break;
            }
        }
        bw.write(sb.toString());
        bw.flush();
    }
}
