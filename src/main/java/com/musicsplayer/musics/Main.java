package com.musicsplayer.musics;

import com.musicsplayer.musics.model.Playlist;
import com.musicsplayer.musics.model.Song;
import com.musicsplayer.musics.service.AudioPlayerService;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.geometry.Pos;


import java.io.File;

public class Main extends Application {

        @Override
        public void start(Stage stage)  {
            BorderPane borderPane = new BorderPane();
            ListView<Song> listView = new ListView<>();
            Playlist playlist = new Playlist();
            AudioPlayerService audioPlayerService = new AudioPlayerService();

            listView.setCellFactory(param -> new ListCell<Song>() {
            @Override
                protected void updateItem(Song song, boolean empty) {
                super.updateItem(song, empty);
                if (empty || song == null){
                    setText(null);
                } else {
                    setText(song.getName());
                }
            }
            });
            listView.setItems(playlist.getPlaylist());

            Button btnAgregarCancion   = new Button("Agregar Musica");
            Button btnEliminarCancion = new Button("Eliminar musica");
            VBox panelLateral = new VBox(new Label("Biblioteca"),
                    btnAgregarCancion,
                    btnEliminarCancion,
                    listView);
            borderPane.setLeft(panelLateral);
            panelLateral.setStyle(
                            "-fx-background-color: black;"
            );
            panelLateral.setPadding(new Insets(10));
            panelLateral.setSpacing(15);
            panelLateral.setAlignment(Pos.TOP_CENTER);
            panelLateral.setPrefWidth(200);
            VBox.setVgrow(listView, Priority.ALWAYS);

            btnAgregarCancion.setOnAction(e -> {
                FileChooser fileChooser = new FileChooser();
                FileChooser.ExtensionFilter filter = new FileChooser.ExtensionFilter("Archivos de audio",
                        "*.mp3", "*.wav", "*.flac","*.m4a","*.aac","*.aiff","*.aif");
                fileChooser.setTitle("Seleccionar canción");
                fileChooser.getExtensionFilters().add(filter);
                File cancion  = fileChooser.showOpenDialog(stage);
                if (cancion != null) {
                    Song song = new Song(cancion);
                    playlist.addSong(song);
                }
            });

            btnEliminarCancion.setOnAction(e -> {
                Song cancionSeleccionada = listView.getSelectionModel().getSelectedItem();
                if(cancionSeleccionada!= null){
                    playlist.removeSong(cancionSeleccionada);
                }
            });


            Label cancionSelecionada = new Label("Ninguna canción seleccionada");
            VBox panelCentral = new VBox(new Label("Music Player"),
                    cancionSelecionada);
           listView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
               if (newValue != null) {
                   cancionSelecionada.setText(newValue.getName());
               } else {
                   cancionSelecionada.setText("Ninguna canción seleccionada");
               }
           });
            borderPane.setCenter(panelCentral);
            panelCentral.setStyle(
                    "-fx-background-color:#393737 ;"
            );
            panelCentral.setPadding(new Insets(15));
            panelCentral.setSpacing(10);
            panelCentral.setAlignment(Pos.CENTER);



            //Controles
            Button btnPlay = new Button("Play");
            Button btnStop = new Button("Stop");
            Button btnPause = new Button("Pause");
            HBox controles = new HBox(
                    btnPlay,
                    btnStop,
                    btnPause
            );
            borderPane.setBottom(controles);
            controles.setStyle(
                    "-fx-background-color: #213056;"
            );
            controles.setPadding(new Insets(10));
            controles.setSpacing(20);
            controles.setAlignment(Pos.CENTER);

            btnPlay.setOnAction(e -> {
               Song song = listView.getSelectionModel().getSelectedItem();
               if(song != null){
                   audioPlayerService.play(song);
               }
            });
            btnStop.setOnAction(e -> {
               audioPlayerService.stop();
            });
            btnPause.setOnAction(e -> {
                audioPlayerService.pause();
            });

            Scene scene = new Scene(borderPane, 800,500);
            stage.setTitle("MusicS Player");
            stage.setScene(scene);
            stage.show();
        }
        public static void main (String[] args) {
            launch(args);
        }
    }


