package edu.odu.cs.cs361;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class CountWordsInDocument {

    /**
     * Count words in a text document. the document can be supplied to standard
     * input or as a file with a path given as a command line argument.
     * @param args a path to a text file
     * @throws IOException if the input cannot be read
     */
    public static void main(String[] args) throws IOException {
        BufferedReader in;
        if (args.length > 0) {
            in = new BufferedReader(new FileReader(args[0]));
        } else {
            in = new BufferedReader(new InputStreamReader(System.in));
        }
        new CountWordsInDocument().run(in);
    }

    private void run(BufferedReader in) throws IOException {
        CountedStrings countedStrings = new CountedStrings();

        // Scan and count the words
        Scanner input = new Scanner(in);
        while (input.hasNext()) {
            String word = input.next();
            countedStrings.add(word.toLowerCase());
        }
        input.close();
        
        reportMostCommonWords(countedStrings, 25);
    }

    private void reportMostCommonWords(CountedStrings countedStrings, int n) {
        int count = 0;
        for (String word: countedStrings) {
            System.out.println(word + " (" + countedStrings.countOf(word) + ")");
            ++count;
            if (count >= n) break;
        }
    }
}