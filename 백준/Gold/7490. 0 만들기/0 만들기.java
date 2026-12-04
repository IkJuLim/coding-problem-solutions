import java.io.*;
import java.util.*;

public class Main {
    private static Queue<String> q = null;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int t = Integer.parseInt(br.readLine());
        q = new LinkedList<>();

        for (int i = 1; i <= t; i++) {
            int n = Integer.parseInt(br.readLine());
            StringBuilder sb = new StringBuilder();
            dfs(1, n, sb, 0, 0, true);

            while (!q.isEmpty()) {
                bw.write(q.poll());
            }
            bw.write("\n");
        }

        bw.flush();
        bw.close();
        br.close();
    }

    private static void dfs(int i, int n, StringBuilder sb, int sum, int tmp, boolean isPositive) {
        int nextSum = isPositive ? sum + (tmp * 10 + i) : sum - (tmp * 10 + i);
        if (i >= n) {
            if (nextSum == 0) {
                q.add(sb.append(i).append("\n").toString());
                sb.delete(sb.length() - 2, sb.length());
            }
            return;
        }

        sb.append(i).append(" ");
        dfs(i + 1, n, sb, sum, tmp * 10 + i, isPositive);
        sb.delete(sb.length() - 1, sb.length());

        sb.append("+");
        dfs(i + 1, n, sb, nextSum, 0, true);
        sb.delete(sb.length() - 1, sb.length());

        sb.append("-");
        dfs(i + 1, n, sb, nextSum, 0, false);
        sb.delete(sb.length() - 2, sb.length());

    }
}