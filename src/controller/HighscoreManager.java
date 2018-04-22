package controller;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.URI;
import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.nio.file.WatchEvent.Kind;
import java.nio.file.WatchEvent.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

import javax.swing.plaf.synth.SynthSeparatorUI;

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
        InputStream is = null;
        InputStreamReader isr = null;
        BufferedReader br = null;
        String s;
        highscores.clear();
        try {
            is = this.getClass().getResourceAsStream(FILE_NAME);
            isr = new InputStreamReader(is);
            br = new BufferedReader(isr);
            while ((s = br.readLine()) != null) {
                highscores.add(Integer.parseInt(s));
            }
            br.close();
            isr.close();
            is.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * checks if the passed score is an actual highscores.
     * @param score 
     */
    public void checkHighscores(final int score) {
        FileWriter fw = null;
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
            if (file.delete()) {
                System.out.println("file has been deleted.");
            }
            try {
                fw = new FileWriter(new File(FILE_NAME));
                for (int i = 0; i < highscores.size(); i++) {
                    fw.write(Integer.toString(highscores.get(i)));
                }
                fw.close();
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
}
