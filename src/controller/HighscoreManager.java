package controller;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;

/**
 *the creation of the HighscoreManager class.
 */
public class HighscoreManager {

    private static final int LAST_HIGHSCORE_INDEX = 9;
    private static final String HOME = System.getProperty("user.home");
    private static final String SEPARATOR = File.separator;
    private static final String FILE_NAME = HOME + SEPARATOR + "Highscores.txt";
    private ArrayList<Integer> highscores = new ArrayList<Integer>();

    /**
     * reads the file and loads the highscore list.
     */
    private void readFile() {
        BufferedReader br = null;
        String s;
        highscores.clear();
        try {
            br = new BufferedReader(new FileReader(new File(FILE_NAME)));
            while ((s = br.readLine()) != null) {
                highscores.add(Integer.parseInt(s));
            }
            br.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * checks if the passed score is an actual highscores.
     * @param score : the final score.
     */
    public void checkHighscores(final int score) {
        BufferedWriter bw = null;
        readFile();
        boolean newHighscoreFound = false;
        File file = new File(FILE_NAME);
        for (int i = 0; i < highscores.size(); i++) {
            if (score > highscores.get(i)) {
                newHighscoreFound = true;
                break;
            }
        }
        if (newHighscoreFound) {
            highscores.add(LAST_HIGHSCORE_INDEX, score);
            Collections.sort(highscores);
            Collections.reverse(highscores);
            for (int i : highscores) {
                System.out.println(i);
            }
            try {
                bw = new BufferedWriter(new FileWriter(new File(FILE_NAME)));
                for (int i = 0; i < highscores.size(); i++) {
                    bw.write(Integer.toString(highscores.get(i)));
                    bw.newLine();
                }
                bw.close();
            } catch (IOException ex1) {
                    System.out.printf("ERROR writing score to file: %s\n", ex1);
                    }
        }
    }

    /**
     * returns an array list of strings containing all the current highscores.
     * @return toBeReturned
     */
    public ArrayList<String> getHighscores() {
        ArrayList<String> toBeReturned = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            try {
                file.createNewFile();
                initializeHighscores();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        try {
            highscores.clear();
            readFile();
            for (int i : highscores) {
                toBeReturned.add(String.valueOf(i));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("There you have your highscores.");
        }
        return toBeReturned;
    }

    private void initializeHighscores() {
        BufferedWriter bw = null;
        try {
            bw = new BufferedWriter(new FileWriter(new File(FILE_NAME)));
            for (int i = 0; i < 10; i++) {
                bw.write(Integer.toString(0));
                bw.newLine();
            }
            bw.close();
        } catch (IOException ex1) {
                System.out.printf("ERROR writing score to file: %s\n", ex1);
        }
    }
}
