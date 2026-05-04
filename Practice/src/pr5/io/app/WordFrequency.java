package pr5.io.app;

import java.io.*;
import java.util.*;

public class WordFrequency {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {
            String line;

            while ((line = br.readLine()) != null) {
                line = line.toLowerCase().replaceAll("[^a-z ]", "");
                String[] words = line.split("\\s+");

                for (String w : words) {
                    if (!w.isEmpty()) {
                        map.put(w, map.getOrDefault(w, 0) + 1);
                    }
                }
            }

            List<Map.Entry<String, Integer>> list = new ArrayList<>(map.entrySet());
            list.sort((a, b) -> b.getValue() - a.getValue());

            try (PrintWriter pw = new PrintWriter("report.txt")) {
                for (var e : list) {
                    pw.println(e.getKey() + " : " + e.getValue());
                }
            }

        }
        catch (FileNotFoundException fnfe) {
        	fnfe.printStackTrace();
        }
        catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }
}