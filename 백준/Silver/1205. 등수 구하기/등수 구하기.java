import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken()), score = Integer.parseInt(st.nextToken()), p = Integer.parseInt(st.nextToken());

        int biggerCnt = 0, sameCnt = 0;
        if (n > 0) {
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                int num = Integer.parseInt(st.nextToken());
                if (num > score) {
                    biggerCnt++;
                } else if (num == score) {
                    sameCnt++;
                } else {
                    break;
                }
            }
        }

        if (biggerCnt + sameCnt + 1 > p) {
            bw.write("-1");
        } else {
            bw.write(String.valueOf(biggerCnt + 1));
        }

        bw.flush();
        bw.close();
        br.close();
    }
}