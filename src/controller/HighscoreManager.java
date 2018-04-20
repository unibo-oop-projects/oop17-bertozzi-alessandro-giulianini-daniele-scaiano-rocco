package controller;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

/**
 *the creation of the HighscoreManager class.
 */
public class HighscoreManager {
    private static final int LAST_HIGHSCORE_INDEX = 9;
    private static final String FILE_NAME = "res\\Highscores.txt";
    private ArrayList<Integer> highscores = new ArrayList<Integer>();

    /**
     * reads the file and loads the highscore list.
     */
    private void readFile() {
        Scanner sc = null;
        try {
            sc = new Scanner(new File(FILE_NAME));
            while (sc.hasNext()) {
                highscores.add(Integer.parseInt(sc.next()));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            sc.close();
        }
    }

    /**
     * checks if the passed score is an actual highscores.
     * @param score 
     */
    public void checkHighscores(final int score) {
        boolean newHighscoreFound = false;
        FileWriter fw = null;
        for (int i = 0; i < highscores.size(); i++) {
            if (score > highscores.get(i)) {
                newHighscoreFound = true;
                highscores.add(LAST_HIGHSCORE_INDEX, score);
                Collections.sort(highscores);
            }
        }
        if (newHighscoreFound) {
            try {
                fw = new FileWriter(FILE_NAME);
                for (int i : highscores) {
                    fw.write(i);
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            } finally {
                try {
                    fw.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * returns an array list of strings containing all the current highscores.
     * @return toBeReturned
     */
    public ArrayList<String> getHighscores() {
        ArrayList<String> toBeReturned = new ArrayList<>();
        try {
            readFile();
            for (int i : highscores) {
                toBeReturned.add(String.valueOf(i));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Here you hava your highscores.");
        }
        return toBeReturned;
    }
}
