import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] lights = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            lights[i] = Integer.parseInt(st.nextToken());
        }

        TreeMap<Integer, Integer> window = new TreeMap<>();
        for (int i = 0; i < 2 * m - 1; i++) {
            window.merge(lights[i], 1, Integer::sum);
        }
        bw.write(window.lastKey() + " ");

        for (int i = 2 * m - 1; i < n; i++) {
            window.merge(lights[i], 1, Integer::sum);

            int remove = lights[i - (2 * m - 1)];
            if (window.get(remove) == 1) {
                window.remove(remove);
            } else {
                window.merge(remove, -1, Integer::sum);
            }

            bw.write(window.lastKey() + " ");
        }

        bw.flush();
        bw.close();
        br.close();
    }
}