import java.io.*;
import java.util.*;

public class Main {

    static int [][] nums = new int[][]{
            {0, 4, 3, 3, 4, 3, 2, 3, 1, 2},
            {4, 0, 5, 3, 2, 5, 6, 1, 5, 4},
            {3, 5, 0, 2, 5, 4, 3, 4, 2, 3},
            {3, 3, 2, 0, 3, 2, 3, 2, 2, 1},
            {4, 2, 5, 3, 0, 3, 4, 3, 3, 2},
            {3, 5, 4, 2, 3, 0, 1, 4, 2, 1},
            {2, 6, 3, 3, 4, 1, 0, 5, 1, 2},
            {3, 1, 4, 2, 3, 4, 5, 0, 4, 3},
            {1, 5, 2, 2, 3, 2, 1, 4, 0, 1},
            {2, 4, 3, 1, 2, 1, 2, 3, 1, 0}};
    static Set<Integer> set = new HashSet<>();
    static List<Map<Integer, List<Integer>>> list;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken()),
                k = Integer.parseInt(st.nextToken()),
                p = Integer.parseInt(st.nextToken());
        StringBuilder x = new StringBuilder(String.format("%" + k + "s", st.nextToken()).replace(' ', '0'));

        f(n, k, p, x);
        bw.write(String.valueOf(set.size() - 1));
        bw.flush();
        bw.close();
        br.close();
    }

    private static void f(int n, int k, int p, StringBuilder x) {
        int num = Integer.valueOf(x.toString());
        if (num >= 1 && num <= n) {
            set.add(num);
        }
        if (k == 0 || p == 0) {
            return;
        }

        for (int i = 0; i < 10; i++) {
            char c = x.charAt(k - 1);
            if (nums[c - '0'][i] <= p) {
                x.setCharAt(k - 1, (char) (i + '0'));
                f(n, k - 1, p - nums[c - '0'][i], x);
                x.setCharAt(k - 1, c);
            }
        }
    }
}