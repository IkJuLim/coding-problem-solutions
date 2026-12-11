import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(br.readLine());
        char[] str1 = br.readLine().toCharArray();
        char[] tar = br.readLine().toCharArray();

        char[] str2 = Arrays.copyOf(str1, n);
        str2[0] = str2[0] == '0' ? '1' : '0';
        str2[1] = str2[1] == '0' ? '1' : '0';

        int cnt = 0;
        for (int i = 0; i < n-1; i++) {
            if (str1[i]!=tar[i]) {
                cnt++;
                str1[i] = str1[i] == '0' ? '1' : '0';
                str1[i+1] = str1[i+1] == '0' ? '1' : '0';
                if (i != n-2)
                    str1[i+2] = str1[i+2] == '0' ? '1' : '0';
            }
        }
        int answer = str1[n - 1] != tar[n - 1] ? -1 : cnt;

        cnt = 0;
        for (int i = 0; i < n-1; i++) {
            if (str2[i]!=tar[i]) {
                cnt++;
                str2[i] = str2[i] == '0' ? '1' : '0';
                str2[i+1] = str2[i+1] == '0' ? '1' : '0';
                if (i != n-2)
                    str2[i+2] = str2[i+2] == '0' ? '1' : '0';
            }
        }

        int answer2 = str2[n - 1] != tar[n - 1] ? -1 : cnt + 1;

        if (answer == -1)
            bw.write(String.valueOf(answer2));
        else if (answer2 == -1)
            bw.write(String.valueOf(answer));
        else
            bw.write(String.valueOf(Math.min(answer, answer2)));

        bw.flush();
        bw.close();
        br.close();
    }
}