import java.io.*;
import java.util.*;

public class Main {

    private static int[] dp = new int[12];

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        dp[1] = 1;
        dp[2] = 2;
        dp[3] = 4;
        int n = Integer.parseInt(br.readLine());
        for (int i = 0; i < n; i++) {
            int num = Integer.parseInt(br.readLine());
            bw.write(String.valueOf(find(num)));
            bw.newLine();
        }

        bw.flush();
        bw.close();
        br.close();
    }

    private static int find(int num) {
        if (num <= 3 || dp[num] != 0) {
            return dp[num];
        }

        return find(num-1)+find(num-2)+find(num-3);
    }
}