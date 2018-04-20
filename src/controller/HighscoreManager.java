package controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

/**
 *the creation of the HighscoreManager class.
 */
public class HighscoreManager {
    private static final int LAST_HIGHSCORE_INDEX = 9;
    private static final String FILE_NAME = "/Highscores.txt";
    private ArrayList<Integer> highscores = new ArrayList<Integer>();

    /**
     * reads the file and loads the highscore list.
     */
    private void readFile() {
        InputStream in = null;
        BufferedReader br = null;
        try {
            in = this.getClass().getResourceAsStream(FILE_NAME);
            br = new BufferedReader(new InputStreamReader(in));
            while (br.readLine() != null) {
                highscores.add(Integer.parseInt(br.readLine()));
                System.out.println(highscores.get(0));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            try {
                in.close();
                br.close();
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            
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
            highscores.clear();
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
