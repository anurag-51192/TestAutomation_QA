package com.assignment.qa;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public class DictionaryService {

    public boolean isEnglishWord(String word) {
        try {
            URL url = new URL("https://api.dictionaryapi.dev/api/v2/entries/en/" + word.toLowerCase());
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            return conn.getResponseCode() == 200;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}