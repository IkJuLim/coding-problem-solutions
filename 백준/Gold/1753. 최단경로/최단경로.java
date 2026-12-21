import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());
        int v = Integer.parseInt(st.nextToken()), e = Integer.parseInt(st.nextToken());
        int n = Integer.parseInt(br.readLine());

        List<int[]>[] graph = new ArrayList[v + 1];

        for (int i = 1; i <= v; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < e; i++) {
            st = new StringTokenizer(br.readLine());

            int v1 = Integer.parseInt(st.nextToken());
            int v2 = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());

            graph[v1].add(new int[]{v2, w});
        }

        int[] costs = new int[v + 1];
        Arrays.fill(costs, Integer.MAX_VALUE);
        costs[n] = 0;

        PriorityQueue<int[]> pq =
                new PriorityQueue<>(Comparator.comparingInt(o -> o[1]));

        pq.add(new int[]{n, 0});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();

            int vertex = curr[0];
            int cost = curr[1];

            if (cost > costs[vertex]) continue;

            for (int[] next : graph[vertex]) {
                int nextVertex = next[0];
                int nextCost = cost + next[1];

                if (nextCost < costs[nextVertex]) {
                    costs[nextVertex] = nextCost;
                    pq.add(new int[]{nextVertex, nextCost});
                }
            }
        }

        for (int i = 1; i <= v; i++) {
            bw.write(costs[i] == Integer.MAX_VALUE ? "INF" : String.valueOf(costs[i]));
            bw.newLine();
        }

        bw.flush();
        bw.close();
        br.close();
    }
}