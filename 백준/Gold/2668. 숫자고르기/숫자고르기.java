import java.io.*;
import java.util.*;
import java.math.*;

public class Main {

    static int[] arr;
    static boolean[] isVisited;
    static ArrayList<Integer> list;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(br.readLine());
        arr = new int[n + 1];
        isVisited = new boolean[n + 1];
        list = new ArrayList<>();
        
        for (int i = 1; i <= n; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }
        
        for(int i = 1; i <= n; i++) {
            isVisited[i] = true;
            dfs(i, i);
            isVisited[i] = false;
        }

        Collections.sort(list);
        bw.write(String.valueOf(list.size()) + "\n");
        for(int i = 0; i < list.size(); i++) {
            bw.write(String.valueOf(list.get(i)) + "\n");
        }

        bw.flush();
        bw.close();
        br.close();
    }

    static void dfs(int start, int target) {
        if(!isVisited[arr[start]]) {
            isVisited[arr[start]] = true;
            dfs(arr[start], target);
            isVisited[arr[start]] = false;
        }

        if(arr[start] == target) {
            list.add(target);
        }
    }
}