import java.io.*;
import java.util.*;

public class Main {

    private static int[] dx = new int[]{-1, 0, 1, 0};
    private static int[] dy = new int[]{0, -1, 0, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = null;

        int t = Integer.parseInt(br.readLine());
        for (int i = 0; i < t; i++) {
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());

            boolean[][] visited = new boolean[n][m];
            boolean[][] map = new boolean[n][m];

            for (int j = 0; j < k; j++) {
                st = new StringTokenizer(br.readLine());
                map[Integer.parseInt(st.nextToken())][Integer.parseInt(st.nextToken())] = true;
            }
            int ret = 0;
            Queue<int[]> q = new ArrayDeque<>();
            for (int j = 0; j < n; j++) {
                for (int l = 0; l < m; l++) {
                    if (map[j][l] && !visited[j][l]) {
                        ret++;
                        visited[j][l] = true;
                        q.add(new int[]{j, l});
                        while (!q.isEmpty()) {
                            int[] curr = q.poll();
                            for (int o = 0; o < 4; o++) {
                                int nextX = curr[0] + dx[o];
                                int nextY = curr[1] + dy[o];
                                if (nextX >= 0 && nextX < n &&
                                        nextY >= 0 && nextY < m &&
                                        map[nextX][nextY] && !visited[nextX][nextY]) {
                                    visited[nextX][nextY] = true;
                                    q.add(new int[]{nextX, nextY});
                                }
                            }
                        }
                    }
                }
            }
            bw.write(String.valueOf(ret));
            bw.newLine();
        }

        bw.flush();
        bw.close();
        br.close();
    }
}