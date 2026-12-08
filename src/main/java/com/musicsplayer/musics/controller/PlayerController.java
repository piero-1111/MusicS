package com.musicsplayer.musics.controller;

import com.musicsplayer.musics.model.Playlist;
import com.musicsplayer.musics.model.Song;
import com.musicsplayer.musics.service.AudioPlayerService;
import com.musicsplayer.musics.service.FileService;

public class PlayerController {
    private final Playlist playlist;
    private final AudioPlayerService audioPlayerService;
    private final FileService fileService;

    public PlayerController(Playlist playlist, AudioPlayerService audioPlayerService, FileService fileService) {
        this.playlist = playlist;
        this.audioPlayerService = audioPlayerService;
        this.fileService = fileService;
    }
    public void play(Song song){
        if(song != null){
            audioPlayerService.play(song);
        }
    }
    public void stop(){
        audioPlayerService.stop();
    }
    public void pause(){
        audioPlayerService.pause();
    }
    public void addSong(Song song){
        if(song != null){
            playlist.addSong(song);
            fileService.savePlaylist(playlist.getPlaylist());
        }
    }
    public void removeSong(Song song){
        if(song != null){
            playlist.removeSong(song);
            fileService.savePlaylist(playlist.getPlaylist());
        }
    }
    public void loadPlaylist(){
        playlist.getPlaylist().addAll(fileService.loadPlaylist());
    }

}
