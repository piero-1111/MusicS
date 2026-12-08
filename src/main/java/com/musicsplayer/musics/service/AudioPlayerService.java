package com.musicsplayer.musics.service;

import com.musicsplayer.musics.model.Song;
import javafx.scene.media.Media;
import javafx.scene.media.MediaException;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;

import java.security.SecureRandom;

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
            media.setOnError(()->{
                MediaException error = media.getError();
                if (error != null) {
                    System.err.println("Error en el archivo "+error.getMessage());
                    System.err.println("Tipo de error: "+ error.getType());

                }
            });
            mediaPlayer = new MediaPlayer(media);
            mediaPlayer.setOnError(()->{
                MediaException error = mediaPlayer.getError();
                if (error != null) {
                    System.err.println("Error al reproducir: "+error.getMessage());
                    System.err.println("Tipo de error: "+ error.getType());
                }
            });
            mediaPlayer.play();
            mediaPlayer.setOnEndOfMedia(()->{
                System.out.println("La canción ha terminado.");
            });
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
    public double getProgress(){
        double progress=0;

        if(mediaPlayer != null){
            double currentTime = mediaPlayer.getCurrentTime().toSeconds();
            double totalDuration= mediaPlayer.getTotalDuration().toSeconds();
            if(!mediaPlayer.getTotalDuration().isUnknown() && totalDuration > 0){
                progress = currentTime/totalDuration;
            }

        }
        return progress;
    }
    public void seek(double progress){
        double nuevoProgreso=0;
        if(mediaPlayer != null){
            double totalDuration = mediaPlayer.getTotalDuration().toSeconds();
            if(!mediaPlayer.getTotalDuration().isUnknown() && totalDuration > 0){
                nuevoProgreso = totalDuration * progress;
                mediaPlayer.seek(Duration.seconds(nuevoProgreso));
            }
        }

    }
    public String formatTime(double time){
        int minutos =0;
        int segundos=0;
        minutos = (int) time/60;
        segundos = (int) time%60;

        return String.format("%02d:%02d", minutos, segundos);
    }
    public double getCurrentTime(){
        double curretTime=0;
        if(mediaPlayer != null){
            curretTime = mediaPlayer.getCurrentTime().toSeconds();
        }
        return curretTime;
    }
    public double getTotalDuration(){
        double totalDuration=0;
        if(mediaPlayer != null&&!mediaPlayer.getTotalDuration().isUnknown()) {
            totalDuration = mediaPlayer.getTotalDuration().toSeconds();
        }
        return totalDuration;
    }
}
