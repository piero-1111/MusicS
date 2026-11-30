package com.musicsplayer.musics.service;

import com.musicsplayer.musics.model.Song;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
public class AudioPlayerService {

    private MediaPlayer mediaPlayer;
    private Song cancionActual;


    public void play(Song song){
        if(song != null){
            if(mediaPlayer != null){
                if (cancionActual == song && mediaPlayer.getStatus() == MediaPlayer.Status.PAUSED){
                    mediaPlayer.play();
                    return;
                } else if( cancionActual == song && mediaPlayer.getStatus() == MediaPlayer.Status.PLAYING){
                    return;
                }
                mediaPlayer.stop();
                mediaPlayer.dispose();
            }
            Media media = new Media(song.getFile().toURI().toString());
            mediaPlayer = new MediaPlayer(media);
            mediaPlayer.play();
            cancionActual = song;
        }
    }
    public void pause(){

        if(mediaPlayer != null){
            mediaPlayer.pause();
        }
    }
    public void stop(){
        if(mediaPlayer != null){
            mediaPlayer.stop();
        }
    }
    public void setVolume(double volume){
        double max = 1.0;
        double min = 0.0;
        if(mediaPlayer != null){
            mediaPlayer.setVolume(Math.max(min, Math.min(max,volume)));
        }
    }
    public MediaPlayer.Status getStatus(){
        if(mediaPlayer != null){
            return mediaPlayer.getStatus();
        } else return null;
    }

}
