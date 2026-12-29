import java.io.*;
import java.util.*;

public class Main {

    static class User {
        int idx;
        int age;
        String name;

        public int getIdx() {
            return idx;
        }

        public int getAge() {
            return age;
        }

        public String getName() {
            return name;
        }

        User(int idx, int age, String name) {
            this.idx = idx;
            this.age = age;
            this.name = name;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = null;

        int n = Integer.parseInt(br.readLine());

        PriorityQueue<User> pq = new PriorityQueue<>(Comparator.comparingInt(User::getAge).thenComparingInt(User::getIdx));

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            pq.add(new User(i, Integer.parseInt(st.nextToken()), st.nextToken()));
        }

        while (!pq.isEmpty()) {
            User user = pq.poll();
            bw.write(String.valueOf(user.getAge()));
            bw.write(' ');
            bw.write(user.getName());
            bw.newLine();
        }

        bw.flush();
        bw.close();
        br.close();
    }
}