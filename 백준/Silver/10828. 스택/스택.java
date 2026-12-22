import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = null;
        Deque<Integer> dq = new ArrayDeque<>();

        int n = Integer.parseInt(br.readLine());
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            String command = st.nextToken();
            if (command.equals("push")) {
                dq.add(Integer.parseInt(st.nextToken()));
            } else if (command.equals("pop")) {
                bw.write(String.valueOf(dq.isEmpty() ? -1 : dq.pollLast()));
                bw.newLine();
            } else if (command.equals("size")) {
                bw.write(String.valueOf(dq.size()));
                bw.newLine();
            } else if (command.equals("empty")) {
                bw.write(dq.isEmpty() ? "1" : "0");
                bw.newLine();
            } else {
                bw.write(String.valueOf(dq.isEmpty() ? -1 : dq.peekLast()));
                bw.newLine();
            }
        }

        bw.flush();
        bw.close();
        br.close();
    }
}