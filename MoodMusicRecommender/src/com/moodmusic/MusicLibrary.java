package com.moodmusic;

import java.io.*;
import java.util.*;

class MusicLibrary {

    ArrayList<Song> songs = new ArrayList<>();
    String filePath = "telugu_songs.txt"; // file with songs

    // Load songs from file when program starts
    MusicLibrary() {
        loadSongs();
    }

    void loadSongs() {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if(parts.length == 2) {
                    songs.add(new Song(parts[0], parts[1].toLowerCase()));
                }
            }
        } catch (IOException e) {
            System.out.println("Songs file not found. Starting fresh.");
        }
    }

    void addSong(String name, String mood) {
        songs.add(new Song(name, mood.toLowerCase()));
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, true))) {
            bw.write(name + "," + mood.toLowerCase());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error saving song.");
        }
    }

    ArrayList<Song> recommendSongs(String mood) {
        ArrayList<Song> recommended = new ArrayList<>();
        for (Song s : songs) {
            if (s.mood.equalsIgnoreCase(mood)) {
                recommended.add(s);
            }
        }
        return recommended;
    }

    Set<String> getMoods() {
        Set<String> moods = new HashSet<>();
        for (Song s : songs) moods.add(s.mood);
        return moods;
    }
}