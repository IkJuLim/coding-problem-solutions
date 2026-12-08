import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = null;

        int n = Integer.parseInt(br.readLine());
        int m = Integer.parseInt(br.readLine());

        if (m == 0) {
            bw.write("YES\n");
            bw.flush();
            bw.close();
            br.close();
            return;
        }

        boolean[][] map = new boolean[n][n];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < n; j++) {
                map[i][j] = st.nextToken().equals("1");
            }
        }

        int[] path = new int[m];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < m; i++) {
            path[i] = Integer.parseInt(st.nextToken()) - 1;
        }

        boolean[] visited = new boolean[n];
        List<Set<Integer>> sets = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (visited[i]) {
                continue;
            }
            Set<Integer> set = new HashSet<>();
            Queue<Integer> q = new ArrayDeque<>();
            q.add(i);
            while (!q.isEmpty()) {
                int curr = q.poll();
                if (visited[curr]) {
                    continue;
                }
                visited[curr] = true;
                set.add(curr);
                for (int j = 0; j < n; j++) {
                    if (map[curr][j] && !visited[j]) {
                        q.add(j);
                    }
                }
            }
            sets.add(set);
        }

        Set<Integer> tmp = null;
        for (Set<Integer> set : sets) {
            if (set.contains(path[0])) {
                tmp = set;
                break;
            }
        }

        for (int i = 0; i < m; i++) {
            if (tmp == null || !tmp.contains(path[i])) {
                bw.write("NO\n");
                bw.flush();
                bw.close();
                br.close();
                return;
            }
        }

        bw.write("YES\n");
        bw.flush();
        bw.close();
        br.close();
    }
}