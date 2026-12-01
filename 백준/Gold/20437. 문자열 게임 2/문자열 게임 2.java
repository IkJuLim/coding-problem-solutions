import java.io.*;
import java.util.*;
import java.math.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int t = Integer.parseInt(st.nextToken());

        for (int i = 0; i < t; i++) {
            String str = br.readLine();
            int k = Integer.parseInt(br.readLine());
            List<Integer>[] lists = new List[26];
            for (int j = 0; j < 26; j++) {
                lists[j] = new ArrayList<>();
            }

            for (int j = 0; j < str.length(); j++) {
                lists[str.charAt(j) - 'a'].add(j);
            }

            int ret1 = Integer.MAX_VALUE, ret2 = Integer.MIN_VALUE;

            for (int j = 0; j < 26; j++) {
                for (int l = 0; l <= lists[j].size() - k; l++) {
                    ret1 = Math.min(ret1, lists[j].get(l + k - 1) - lists[j].get(l) + 1);
                    ret2 = Math.max(ret2, lists[j].get(l + k - 1) - lists[j].get(l) + 1);
                }
            }

            if (ret1 == Integer.MAX_VALUE) {
                bw.write(String.valueOf("-1\n"));
            } else {
                bw.write(String.valueOf(ret1 + " " + ret2 + "\n"));
            }
        }

        bw.flush();
        bw.close();
        br.close();
    }
}