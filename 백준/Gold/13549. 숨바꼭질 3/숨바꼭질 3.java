import java.io.*;
import java.util.*;
import java.math.*;

public class Main {
    private static final int MAX = 100_000;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken()), k= Integer.parseInt(st.nextToken());

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (o1, o2) -> Integer.compare(o1[1], o2[1])
        );
        pq.add(new int[]{n, 0});

        int ret = 0;
        boolean[] visited = new boolean[1 + MAX];

        int[] time = new int[1 + MAX];
        Arrays.fill(time, 1 + MAX);
        time[n] = 0;

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();

            if (curr[0] == k) {
                ret = curr[1];
                break;
            }

            if (visited[curr[0]]) continue;
            visited[curr[0]] = true;

            if (curr[0] - 1 >= 0 && !visited[curr[0] - 1] && (time[curr[0] - 1] > time[curr[0]] + 1)) {
                pq.add(new int[]{curr[0] - 1, curr[1] + 1});
                time[curr[0] - 1] = time[curr[0]] + 1;
            }

            if (curr[0] + 1 <= MAX && !visited[curr[0] + 1] && (time[curr[0] + 1] > time[curr[0]] + 1)) {
                pq.add(new int[]{curr[0] + 1, curr[1] + 1});
                time[curr[0] + 1] = time[curr[0]] + 1;
            }

            if (curr[0] * 2 <= MAX && !visited[curr[0] * 2] && (time[curr[0] * 2] > time[curr[0]])) {
                pq.add(new int[]{curr[0] * 2, curr[1]});
                time[curr[0] * 2] = time[curr[0]];
            }
        }

        bw.write(String.valueOf(ret));
        bw.flush();
        bw.close();
        br.close();
    }
}