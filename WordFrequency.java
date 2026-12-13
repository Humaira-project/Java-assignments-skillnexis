package week3;



import java.io.*;
import java.util.*;

public class WordFrequency {

    public static void main(String[] args) {

        HashMap<String, Integer> frequency = new HashMap<>();

        // Read input file
        try {
            BufferedReader br = new BufferedReader(
                new FileReader("input.txt"));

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

            // Write results to output file
            BufferedWriter bw = new BufferedWriter(
                new FileWriter("output.txt"));

            for (Map.Entry<String, Integer> entry
                    : frequency.entrySet()) {

                bw.write(entry.getKey() + " : " + entry.getValue());
                bw.newLine();
            }

            bw.close();

            System.out.println("Word frequency counted successfully!");
            System.out.println("Results saved in output.txt");

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}


