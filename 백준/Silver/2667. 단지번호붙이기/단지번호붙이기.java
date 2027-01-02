import java.io.*;
import java.util.*;

public class Main {

    private static int[] dx = new int[]{-1, 0, 1, 0};
    private static int[] dy = new int[]{0, -1, 0, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(br.readLine());
        boolean[][] map = new boolean[n][n];
        for (int i = 0; i < n; i++) {
            String str = br.readLine();
            for (int j = 0; j < n; j++) {
                map[i][j] = str.charAt(j) == '1';
            }
        }

        Queue<int[]> q = new ArrayDeque<>();
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (map[i][j]) {
                    int cnt = 0;
                    q.add(new int[]{i, j});
                    map[i][j] = false;
                    while (!q.isEmpty()) {
                        int[] curr = q.poll();
                        cnt++;
                        for (int k = 0; k < 4; k++) {
                            int nextX = curr[0] + dx[k];
                            int nextY = curr[1] + dy[k];
                            if (nextX >= 0 && nextX < n && nextY >= 0 && nextY < n && map[nextX][nextY]) {
                                q.add(new int[]{nextX, nextY});
                                map[nextX][nextY] = false;
                            }
                        }
                    }
                    list.add(cnt);
                }
            }
        }

        list.sort(Integer::compareTo);

        bw.write(String.valueOf(list.size()));
        bw.newLine();
        for (int i = 0; i < list.size(); i++) {
            bw.write(String.valueOf(list.get(i)));
            bw.newLine();
        }

        bw.flush();
        bw.close();
        br.close();
    }
}