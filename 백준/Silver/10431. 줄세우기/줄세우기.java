import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = null;

        int n = Integer.parseInt(br.readLine());
        for (int i = 0; i < n; i++) {
            int ret = 0;
            List<Integer> heights = new ArrayList<>();
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            for (int j = 0; j < 20; j++) {
                int height = Integer.parseInt(st.nextToken());
                int idx = 0;
                for (int k = 0; k < j; k++) {
                    if (heights.get(k) > height) {
                        ret += j - idx;
                        break;
                    }
                    idx++;
                }
                heights.add(idx, height);
            }
            bw.write(new StringBuilder().append(a).append(" ").append(ret).append("\n").toString());
        }
        bw.flush();
        bw.close();
        br.close();
    }
}