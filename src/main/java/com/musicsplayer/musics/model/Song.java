package com.musicsplayer.musics.model;

import java.io.File;

public class Song {
    private File file;

    public Song(File file) {
        this.file = file;
    }

    public String getName() {
        return file.getName();
    }

    public String getPath() {
        return file.getPath();
    }
    public File getFile() {
        return file;
    }
}
