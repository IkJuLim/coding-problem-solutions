import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        PriorityQueue<int[]> pq = new PriorityQueue<>((o1, o2) -> o2[1] - o1[1]);
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            pq.offer(new int[]{Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()) * 100000000 + Integer.parseInt(st.nextToken()) * 10000 + Integer.parseInt(st.nextToken())});
        }
        int cnt = 0;
        int sameCnt = 0;
        int prev = -1;
        while (true) {
            int[] curr = pq.poll();

            if (prev == curr[1]) {
                sameCnt++;
            } else if (sameCnt != 0) {
                cnt += sameCnt;
                sameCnt = 0;
            } else {
                cnt++;
            }
            if (curr[0] == k) {
                bw.write(String.valueOf(cnt));
                break;
            }
            prev = curr[1];
        }

        bw.flush();
        bw.close();
        br.close();
    }
}