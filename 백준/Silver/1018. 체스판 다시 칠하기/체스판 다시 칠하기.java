import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        boolean[][] board = new boolean[n][m]; // White : true / Black : false
        for (int i = 0; i < n; i++) {
            String str = br.readLine();
            for (int j = 0; j < m; j++) {
                board[i][j] = str.charAt(j) == 'W';
            }
        }

        int ret = Integer.MAX_VALUE;
        for (int i = 0; i <= n - 8; i++) {
            for (int j = 0; j <= m - 8; j++) {
                ret = Math.min(ret, find(i, j, board));
            }
        }

        bw.write(String.valueOf(ret));
        bw.flush();
        bw.close();
        br.close();
    }

    private static int find(int x, int y, boolean[][] board) {
        int cnt = 0;
        boolean curr = true;
        for (int i = x; i < x + 8; i++) {
            for (int j = y; j < y + 8; j++) {
                if (board[i][j] == curr) {
                    cnt++;
                }
                curr = !curr;
            }
            curr = !curr;
        }

        return Math.min(cnt, 64 - cnt);
    }
}