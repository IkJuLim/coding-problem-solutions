import java.io.*;
import java.util.*;
import java.math.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(br.readLine());

        Deque<int[]> deque = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();
        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 1; i <= n; i++) {
            int height = Integer.parseInt(st.nextToken());

            while (!deque.isEmpty() && deque.peek()[1] < height) {
                deque.pop();
            }

            if (deque.isEmpty()) {
                sb.append("0 ");
            } else {
                sb.append(deque.peek()[0]).append(" ");
            }

            deque.push(new int[]{i, height});
        }

        bw.write(sb.toString());

        bw.flush();
        bw.close();
        br.close();
    }
}