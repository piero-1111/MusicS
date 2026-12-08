package com.musicsplayer.musics.service;

import com.musicsplayer.musics.model.Playlist;
import com.musicsplayer.musics.model.Song;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.*;

public class FileService {
    private final File playlistFile;

    public FileService() {
        String userHome = System.getProperty("user.home");
        File musicSFolder = new File(userHome, ".MusicS");
        playlistFile = new File(musicSFolder, "playlist.txt");
    }

    public void savePlaylist(ObservableList<Song> playlists) {
        playlistFile.getParentFile().mkdirs();
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(playlistFile))) {

            for (Song song : playlists) {
                bw.write(song.getPath());
                bw.newLine();
        }
    }catch(IOException e){
        e.printStackTrace();}
    }
    public ObservableList<Song> loadPlaylist(){
        ObservableList<Song>playlist = FXCollections.observableArrayList();

        if(!playlistFile.exists()){
            return playlist;
        }
        try(BufferedReader br = new BufferedReader(new FileReader(playlistFile))) {
            String line;
            while((line = br.readLine()) != null){
                File file = new File(line);

                if(file.exists()){
                    Song song = new Song(file);
                    playlist.add(song);
                }
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return playlist;
    }
}
