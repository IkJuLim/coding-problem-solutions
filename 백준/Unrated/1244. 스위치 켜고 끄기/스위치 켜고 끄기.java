import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(br.readLine());

        boolean[] switches = new boolean[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            switches[i] = st.nextToken().equals("1");
        }

        int m = Integer.parseInt(br.readLine());
        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            boolean isMale = st.nextToken().equals("1");
            int num = Integer.valueOf(st.nextToken());
            if (isMale) {
                for (int j = num; j - 1 < n; j += num) {
                    switches[j - 1] = !switches[j - 1];
                }
            } else {
                int start = num - 1, end = num - 1;
                while (start - 1 >= 0 && end + 1 < n && switches[start - 1] == switches[end + 1]) {
                    start--;
                    end++;
                }
                for (int j = start; j <= end; j++) {
                    switches[j] = !switches[j];
                }
            }
        }
        for (int i = 0; i < n; i++) {
            bw.write(switches[i] ? "1 " : "0 ");
            if ((i + 1) % 20 == 0) {
                bw.newLine();
            }
        }

        bw.flush();
        bw.close();
        br.close();
    }
}