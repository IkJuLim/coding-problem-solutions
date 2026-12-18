import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(br.readLine());

        String[] strings = new String[n];

        for (int i = 0; i < n; i++) {
            strings[i] = br.readLine();
        }

        int heartX = 0, heartY = 0;
        int leftArm = 0, rightArm = 0, waist = 0, leftLeg = 0, rightLeg = 0;
        for (int i = 0; i < n; i++) {
            if (strings[i].contains("*")) {
                heartX = strings[i].indexOf('*');
                heartY = i + 1;
                break;
            }
        }

        for (int i = heartY + 1; i < n; i++) {
            if (strings[i].charAt(heartX) == '*') {
                waist++;
            } else {
                break;
            }
        }

        for (int i = heartX - 1; i >= 0; i--) {
            if (strings[heartY].charAt(i) == '*') {
                leftArm++;
            } else {
                break;
            }
        }

        for (int i = heartX + 1; i < n; i++) {
            if (strings[heartY].charAt(i) == '*') {
                rightArm++;
            } else {
                break;
            }
        }
        for (int i = heartY + waist; i < n; i++) {

            if (strings[i].charAt(heartX - 1) == '*') {
                leftLeg++;
            }
            if (strings[i].charAt(heartX + 1) == '*') {
                rightLeg++;
            }
        }

        bw.write((heartY + 1) + " " + (heartX + 1) + "\n");
        bw.write(leftArm + " " + rightArm + " " + waist + " " + leftLeg + " " + rightLeg);

        bw.flush();
        bw.close();
        br.close();
    }
}