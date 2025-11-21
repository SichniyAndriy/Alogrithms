package home.sichniy_andriy;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;


public class Main {

    private static final String NOT_MATCH = "-1\n";

    public static void main(String[] args) {
        File inputFile = new File("input.txt");
        File outputFile = new File("output.txt");

        if (inputFile.exists() && inputFile.isFile()) {
            try(
                BufferedReader br = new BufferedReader(new FileReader(inputFile, StandardCharsets.UTF_8));
                BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile, StandardCharsets.UTF_8))
            ) {
                String line1 = br.readLine();
                String[] arr = line1.split(" ");
                final int n = Integer.parseInt(arr[0]);
                if (n < 1 || n > 0x1E5) {
                    writeAndFlush(bw, NOT_MATCH);
                    return;
                }
                int q = Integer.parseInt(arr[1]);
                if (q < 1 || q > 0x1E5) {
                    writeAndFlush(bw, NOT_MATCH);
                    return;
                }
                String characters = br.readLine();
                String query;
                while((query = br.readLine()) != null && q > 0){
                    String[] arrQuery = query.split(" ");
                    int l = Integer.parseInt(arrQuery[0]);
                    if (l < 1 || l > n) {
                        writeAndFlush(bw, NOT_MATCH);
                        continue;
                    }
                    int r = Integer.parseInt(arrQuery[1]);
                    if (r < 1 || r > n || l > r) {
                        writeAndFlush(bw, NOT_MATCH);
                        continue;
                    }
                    int k = Integer.parseInt(arrQuery[2]);
                    if (k < 1 || k > n) {
                       writeAndFlush(bw, NOT_MATCH);
                        continue;
                    }
                    int val = r - l + 1;
                    if (k < val || k == val) {
                        int res = findOccurrence(characters.substring(l - 1, r), --k);
                        writeAndFlush(bw, res + "\n");
                    } else {
                        writeAndFlush(bw, NOT_MATCH);
                    }
                    --q;
                }
            } catch (IOException e) {
                throw new RuntimeException(e.getMessage(), e);
            }
        }
    }

    private static int findOccurrence(String line, int pos) {
        char[] characters = line.toCharArray();
        char targetCharacter = characters[pos];
        int counter = countOccurrences(targetCharacter, characters, pos + 1);
        int match = 0;
        for (int i = 0; i < characters.length; ++i) {
            if (characters[i] != targetCharacter && ++match == counter) {
                return i + 1;
            }
        }
        return -1;
    }

    private static int countOccurrences(char s, char[] arr, int k) {
        int counter = 0;
        for (int i = 0; i < k; ++i) {
            if (s == arr[i]) {
                ++counter;
            }
        }
        return counter;
    }

    private static void writeAndFlush(BufferedWriter bw, String line) throws IOException {
        bw.write(line);
        bw.flush();
    }

}
