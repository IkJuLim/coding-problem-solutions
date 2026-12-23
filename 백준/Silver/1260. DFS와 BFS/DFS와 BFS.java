import java.io.*;
import java.util.*;

public class Main {

    private static boolean[] visited;
    private static List<Integer>[] graph;
    private static StringBuilder sb;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int v = Integer.parseInt(st.nextToken());
        int e = Integer.parseInt(st.nextToken());
        int n = Integer.parseInt(st.nextToken()) - 1;

        visited = new boolean[v];
        graph = new List[v];
        sb = new StringBuilder();

        for (int i = 0; i < v; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < e; i++) {
            st = new StringTokenizer(br.readLine());

            int start = Integer.parseInt(st.nextToken()) - 1;
            int end = Integer.parseInt(st.nextToken()) - 1;

            graph[start].add(end);
            graph[end].add(start);
        }

        for (int i = 0; i < v; i++) {
            Collections.sort(graph[i]);
        }

        visited[n] = true;
        sb.append(n + 1).append(" ");
        dfs(n);

        bw.write(sb.toString().trim());
        bw.newLine();

        visited = new boolean[v];
        sb = new StringBuilder();

        bfs(n);

        bw.write(sb.toString().trim());
        bw.newLine();

        bw.flush();
        bw.close();
        br.close();
    }

    private static void dfs(int currNode) {
        for (int nextNode : graph[currNode]) {
            if (!visited[nextNode]) {
                visited[nextNode] = true;
                sb.append(nextNode + 1).append(" ");

                dfs(nextNode);
            }
        }
    }

    private static void bfs(int currNode) {
        Queue<Integer> q = new LinkedList<>();

        q.add(currNode);
        visited[currNode] = true;

        while (!q.isEmpty()) {
            int tmp = q.poll();
            sb.append(tmp + 1).append(" ");

            for (int nextNode : graph[tmp]) {
                if (!visited[nextNode]) {
                    visited[nextNode] = true;
                    q.add(nextNode);
                }
            }
        }
    }
}