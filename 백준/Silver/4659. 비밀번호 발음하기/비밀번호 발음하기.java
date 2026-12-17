import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        Set<Character> vowels = Set.of('a', 'e', 'i', 'o', 'u');

        String str = br.readLine();

        while (!str.equals("end")) {
            boolean containsVowel = false, ret = true;
            int vowelsCnt = 0;
            int consonantCnt = 0;
            char prev = ' ';

            for (char c : str.toCharArray()) {
                if (vowels.contains(c)) {
                    containsVowel = true;
                    vowelsCnt++;
                    consonantCnt = 0;
                } else {
                    vowelsCnt = 0;
                    consonantCnt++;
                }
                if (vowelsCnt == 3 || consonantCnt == 3 || (prev == c && !(c == 'e' || c == 'o'))) {
                    ret = false;
                    break;
                }

                prev = c;
            }

            bw.write("<");
            bw.write(str);
            if (ret && containsVowel) {
                bw.write("> is acceptable.\n");
            } else {
                bw.write("> is not acceptable.\n");
            }
            str = br.readLine();
        }

        bw.flush();
        bw.close();
        br.close();
    }
}