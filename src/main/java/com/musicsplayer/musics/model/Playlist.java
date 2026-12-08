package com.musicsplayer.musics.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Playlist {
    private ObservableList<Song> playlist = FXCollections.observableArrayList();

    public Playlist() {
    }

    public ObservableList<Song> getPlaylist() {
        return playlist;
    }
    public void addSong(Song song){
        playlist.add(song);

    }
    public void removeSong(Song song){
        playlist.remove(song);
    }
    public int getSongCount(){
        return playlist.size();
    }
}
