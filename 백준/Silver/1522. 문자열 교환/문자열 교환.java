import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        String str = br.readLine();
        int aCnt = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == 'a') {
                aCnt++;
            }
        }

        int startIdx = 0, currBCnt = 0, ret = Integer.MAX_VALUE;
        for (int i = 0; i < aCnt; i++) {
            if (str.charAt(i) == 'b') {
                currBCnt++;
            }
        }
        startIdx++;
        ret = Math.min(ret, currBCnt);
        while (startIdx < str.length()) {
            int l = startIdx, r = (startIdx + aCnt - 1) % str.length();
            if (str.charAt(l - 1) == 'b') {
                currBCnt--;
            }
            if (str.charAt(r) == 'b') {
                currBCnt++;
            }

            ret = Math.min(ret, currBCnt);
            startIdx++;
        }

        bw.write(String.valueOf(ret));
        bw.flush();
        bw.close();
        br.close();
    }
}