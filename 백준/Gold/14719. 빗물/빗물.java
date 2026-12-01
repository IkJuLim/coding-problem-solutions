import java.io.*;
import java.util.*;
import java.math.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int h = Integer.parseInt(st.nextToken()), w = Integer.parseInt(st.nextToken());
        int[] heights = new int[w];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < w; i++) {
            heights[i] = Integer.parseInt(st.nextToken());
        }


        int l = 0, r = w - 1, lMax = heights[l], rMax = heights[r], ret = 0;
        while (l < r) {
            if (heights[l] > heights[r]) {
                if (heights[r] < rMax) {
                    ret += rMax - heights[r];
                } else {
                    rMax = heights[r];
                }
                r--;
            } else {
                if (heights[l] < lMax) {
                    ret += lMax - heights[l];
                } else {
                    lMax = heights[l];
                }
                l++;
            }
        }

        bw.write(String.valueOf(ret));
        bw.flush();
        bw.close();
        br.close();
    }
}