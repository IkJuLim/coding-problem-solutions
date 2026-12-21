import java.io.*;
import java.util.*;

public class Main {

    private static int[] dx = new int[]{1, -1, 0, 0, 0, 0};
    private static int[] dy = new int[]{0, 0, 1, -1, 0, 0};
    private static int[] dz = new int[]{0, 0, 0, 0, 1, -1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int w = Integer.parseInt(st.nextToken()), d = Integer.parseInt(st.nextToken()), h = Integer.parseInt(st.nextToken());
        int unripeCnt = 0, ret = 0;
        List<int[]> ripePosList = new ArrayList<>();

        int[][][] tomatoBox = new int[w][d][h];

        for (int i = 0; i < h; i++) {
            for (int j = 0; j < d; j++) {
                st = new StringTokenizer(br.readLine());
                for (int k = 0; k < w; k++) {
                    tomatoBox[k][j][i] = Integer.parseInt(st.nextToken());
                    if (tomatoBox[k][j][i] == 1) {
                        ripePosList.add(new int[]{k, j, i});
                    } else if (tomatoBox[k][j][i] == 0) {
                        unripeCnt++;
                    }
                }
            }
        }

        while (unripeCnt != 0) {
            if (ripePosList.isEmpty()) {
                ret = -1;
                break;
            }
            
            List<int[]> nextRipePosList = new ArrayList<>();
            for (int[] ripePos : ripePosList) {
                for (int i = 0; i < 6; i++) {
                    int nextX = ripePos[0] + dx[i];
                    int nextY = ripePos[1] + dy[i];
                    int nextZ = ripePos[2] + dz[i];

                    if (nextX >= 0 && nextX < w &&
                            nextY >= 0 && nextY < d &&
                            nextZ >= 0 && nextZ < h &&
                            tomatoBox[nextX][nextY][nextZ] == 0) {
                        tomatoBox[nextX][nextY][nextZ] = 1;
                        unripeCnt--;
                        nextRipePosList.add(new int[]{nextX, nextY, nextZ});
                    }
                }
            }
            ret++;
            ripePosList = nextRipePosList;
        }

        bw.write(String.valueOf(ret));
        bw.flush();
        bw.close();
        br.close();
    }
}