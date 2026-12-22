import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        PriorityQueue<String> pq = new PriorityQueue<>(
                Comparator.comparingInt(String::length)
                        .thenComparing(Comparator.naturalOrder())
        );
        
        int n = Integer.parseInt(br.readLine());

        for (int i = 0; i < n; i++) {
            String str = br.readLine();
            if (!pq.contains(str)) {
                pq.add(str);
            }
        }

        while (!pq.isEmpty()) {
            bw.write(pq.poll());
            bw.newLine();
        }
        
        bw.flush();
        bw.close();
        br.close();
    }
}