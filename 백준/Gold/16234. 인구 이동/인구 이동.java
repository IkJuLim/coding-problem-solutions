import java.io.*;
import java.util.*;

public class Main {

    static int[] dx = {1, 0, -1, 0};
    static int[] dy = {0, 1, 0, -1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int l = Integer.parseInt(st.nextToken());
        int r = Integer.parseInt(st.nextToken());

        int[][] map = new int[n][n];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < n; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int step = 0;

        while (true) {
            boolean[][] visited = new boolean[n][n];
            List<List<int[]>> unions = new ArrayList<>();
            List<Integer> sums = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (visited[i][j]) {
                        continue;
                    }

                    Queue<int[]> q = new ArrayDeque<>();
                    List<int[]> union = new ArrayList<>();
                    int sum = 0;

                    q.add(new int[]{i, j});
                    visited[i][j] = true;

                    while (!q.isEmpty()) {
                        int[] curr = q.poll();
                        union.add(curr);
                        sum += map[curr[0]][curr[1]];

                        for (int k = 0; k < 4; k++) {
                            int nx = curr[0] + dx[k];
                            int ny = curr[1] + dy[k];

                            if (nx < 0 || nx >= n || ny < 0 || ny >= n || visited[nx][ny]) {
                                continue;
                            }

                            int diff = Math.abs(map[curr[0]][curr[1]] - map[nx][ny]);
                            if (diff >= l && diff <= r) {
                                visited[nx][ny] = true;
                                q.add(new int[]{nx, ny});
                            }
                        }
                    }

                    if (union.size() >= 2) {
                        unions.add(union);
                        sums.add(sum);
                    }
                }
            }

            if (unions.isEmpty()) {
                break;
            }

            for (int k = 0; k < unions.size(); k++) {
                List<int[]> union = unions.get(k);
                int nextV = sums.get(k) / union.size();
                for (int[] curr : union) {
                    map[curr[0]][curr[1]] = nextV;
                }
            }

            step++;
        }

        bw.write(String.valueOf(step));
        bw.flush();
        bw.close();
        br.close();
    }
}