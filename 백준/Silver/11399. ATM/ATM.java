import java.io.*;
import java.util.*;

public class Main {

    private static boolean[] visited;
    private static List<Integer>[] graph;
    private static StringBuilder sb;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(br.readLine());

        List<Integer> list = new ArrayList<>();
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            list.add(Integer.parseInt(st.nextToken()));
        }
        list.sort(Integer::compareTo);

        int ret = 0;
        for (int i = 0; i < n; i++) {
            ret += list.get(i) * (n - i);
        }

        bw.write(String.valueOf(ret));
        bw.flush();
        bw.close();
        br.close();
    }
}