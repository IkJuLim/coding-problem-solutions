import java.io.*;
import java.util.*;
import java.math.*;

public class Main {
    private static final int MAX = 100_000;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken()), m = Integer.parseInt(st.nextToken());

        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n + m; i++) {
            st = new StringTokenizer(br.readLine());
            map.put(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()));
        }

        Queue<int[]> queue = new LinkedList<>();
        boolean[] visited = new boolean[101];
        queue.offer(new int[] {1, 0});
        visited[1] = true;

        while(!queue.isEmpty()) {
            int[] curr = queue.poll();

            for(int i = 1; i <= 6; i++) {
                int next = curr[0] + i;

                if(next > 100) continue;

                if(map.containsKey(next)) {
                    next = map.get(next);
                }

                if(!visited[next]) {
                    visited[next] = true;
                    queue.offer(new int[] {next, curr[1] + 1});

                    if(next == 100) {
                        bw.write(String.valueOf(curr[1] + 1));
                        break;
                    }
                }
            }
        }

        bw.flush();
        bw.close();
        br.close();
    }
}