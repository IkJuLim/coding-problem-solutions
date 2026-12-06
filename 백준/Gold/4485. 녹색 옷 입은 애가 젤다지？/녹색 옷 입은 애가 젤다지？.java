import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = null;

        int n = Integer.parseInt(br.readLine());
        int cnt = 0;

        while (n != 0) {
            int[][] nums = new int[n][n];
            boolean[][] visited = new boolean[n][n];
            for (int i = 0; i < n; i++) {
                st = new StringTokenizer(br.readLine());
                for (int j = 0; j < n; j++) {
                    nums[i][j] = Integer.parseInt(st.nextToken());
                }
            }

            PriorityQueue<int[]> pq = new PriorityQueue<>((o1, o2) -> o1[2] - o2[2]);
            pq.add(new int[]{0, 0, nums[0][0]});
            while (!visited[n-1][n-1]) {
                int[] curr = pq.poll();
                if (curr[0] == n - 1 && curr[1] == n - 1) {
                    bw.write(String.format("Problem %d: %d\n", ++cnt, curr[2]));
                }
                visited[curr[0]][curr[1]] = true;
                if (curr[0] + 1 >= 0 && curr[0] + 1 < n && curr[1] >= 0 && curr[1] < n && !visited[curr[0] + 1][curr[1]]) {
                    pq.add(new int[]{curr[0] + 1, curr[1], curr[2] + nums[curr[0] + 1][curr[1]]});
                }
                if (curr[0] >= 0 && curr[0] < n && curr[1] + 1 >= 0 && curr[1] + 1 < n && !visited[curr[0]][curr[1] + 1]) {
                    pq.add(new int[]{curr[0], curr[1] + 1, curr[2] + nums[curr[0]][curr[1] + 1]});
                }
                if (curr[0] - 1 >= 0 && curr[0] - 1 < n && curr[1] >= 0 && curr[1] < n && !visited[curr[0] - 1][curr[1]]) {
                    pq.add(new int[]{curr[0] - 1, curr[1], curr[2] + nums[curr[0] - 1][curr[1]]});
                }
                if (curr[0] >= 0 && curr[0] < n && curr[1] - 1 >= 0 && curr[1] - 1 < n && !visited[curr[0]][curr[1] - 1]) {
                    pq.add(new int[]{curr[0], curr[1] - 1, curr[2] + nums[curr[0]][curr[1] - 1]});
                }
            }

            n = Integer.parseInt(br.readLine());
        }

        bw.flush();
        bw.close();
        br.close();
    }
}