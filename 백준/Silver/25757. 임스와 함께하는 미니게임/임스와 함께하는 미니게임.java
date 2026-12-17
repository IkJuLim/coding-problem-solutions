import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        Set<String> players = new HashSet<>();
        int n = Integer.parseInt(st.nextToken());
        char game = st.nextToken().charAt(0);

        for (int i = 0; i < n; i++) {
            players.add(br.readLine());
        }

        if (game == 'Y') {
            bw.write(String.valueOf(players.size() / 1));
        } else if (game == 'F') {
            bw.write(String.valueOf(players.size() / 2));
        } else if (game == 'O') {
            bw.write(String.valueOf(players.size() / 3));
        }

        bw.flush();
        bw.close();
        br.close();
    }
}