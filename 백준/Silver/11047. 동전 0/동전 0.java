import java.io.*;
import java.util.*;

public class Main {
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(Integer.parseInt(br.readLine()));
        }

        int ret = 0;
        for (int i = n - 1; i >= 0; i--) {
            int currCoin = k / list.get(i);
            ret += currCoin;
            k -= currCoin * list.get(i);
        }

        bw.write(String.valueOf(ret));
        bw.flush();
        bw.close();
        br.close();
    }
}