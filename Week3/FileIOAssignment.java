
package week3;

import java.io.*;
import java.util.*;

public class FileIOAssignment {

    public static void main(String[] args) {

        Map<String, Integer> frequency = new LinkedHashMap<>();

        try {
            BufferedReader br = new BufferedReader(
            		new FileReader("src/week3/input.txt"));

            String line;

            while ((line = br.readLine()) != null) {

                String[] words = line.toLowerCase().split("\\W+");

                for (String word : words) {
                    if (!word.isEmpty()) {
                        frequency.put(word,
                            frequency.getOrDefault(word, 0) + 1);
                    }
                }
            }

            br.close();

            BufferedWriter bw = new BufferedWriter(
            		new FileWriter("src/week3/output.txt"));

            for (Map.Entry<String, Integer> entry : frequency.entrySet()) {
                bw.write(entry.getKey() + " : " + entry.getValue());
                bw.newLine();
            }

            bw.close();

            System.out.println("Word frequency counted successfully!");
            System.out.println("Result saved in output.txt");

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
