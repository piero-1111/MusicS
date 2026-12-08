package com.musicsplayer.musics;

import com.musicsplayer.musics.controller.PlayerController;
import com.musicsplayer.musics.model.Playlist;
import com.musicsplayer.musics.model.Song;
import com.musicsplayer.musics.service.AudioPlayerService;
import com.musicsplayer.musics.service.FileService;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.util.Duration;


import java.io.File;

public class Main extends Application {

        @Override
        public void start(Stage stage)  {
            BorderPane borderPane = new BorderPane();
            ListView<Song> listView = new ListView<>();
            Playlist playlist = new Playlist();
            AudioPlayerService audioPlayerService = new AudioPlayerService();
            FileService fileService = new FileService();

            PlayerController playerController = new PlayerController(playlist, audioPlayerService, fileService);
            playerController.loadPlaylist();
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

                Song song = new Song(cancion);
                playerController.addSong(song);

            });

            btnEliminarCancion.setOnAction(e -> {
                Song cancionSeleccionada = listView.getSelectionModel().getSelectedItem();
                playerController.removeSong(cancionSeleccionada);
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

            Label currentTimeLabel = new Label("00:00");
            currentTimeLabel.setStyle(
                    "-fx-text-fill: white;"+
                    "-fx-font-weight: 300; "
            );

            Label totalTimeLabel = new Label("00:00");
            totalTimeLabel.setStyle(
                            "-fx-text-fill: white;"+
                                    "-fx-font-weight: 300; "

            );
            Region spacer = new Region();
            HBox.setHgrow(spacer,Priority.ALWAYS);
            HBox timeConteiner = new HBox(
                    currentTimeLabel,
                    spacer,
                    totalTimeLabel);
            timeConteiner.setAlignment(Pos.CENTER);


            Slider progressSlider = new Slider(0,1,0);
            boolean[] actualizandoSlider = {false};
            Timeline timeline = new Timeline(
                    new KeyFrame(Duration.millis(100), e ->{
                        if(!progressSlider.isValueChanging()){
                            actualizandoSlider[0] = true;
                            progressSlider.setValue(audioPlayerService.getProgress());
                            actualizandoSlider[0] = false;
                        }
                        currentTimeLabel.setText(audioPlayerService.formatTime(audioPlayerService.getCurrentTime()));
                        totalTimeLabel.setText(audioPlayerService.formatTime(audioPlayerService.getTotalDuration()));
                    })
            );

            progressSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
                if(!actualizandoSlider[0]&&!progressSlider.isValueChanging()){
                    audioPlayerService.seek(newValue.doubleValue());
                }
            });
            progressSlider.valueChangingProperty().addListener((observable, wasChanging, isNowChanging) -> {
               if(!isNowChanging){
                   audioPlayerService.seek(progressSlider.getValue());
               }
            });


            timeline.setCycleCount(Timeline.INDEFINITE);
            timeline.play();

            Slider sliderVolume = new Slider(0,100,50);
            sliderVolume.setShowTickMarks(false);
            sliderVolume.setShowTickLabels(false);
            sliderVolume.setPrefWidth(120);
            Button muteButton = new Button("Mute");
            boolean[] muted = {false};
            double[] previousVolume = {0.5};
            boolean[] chagingVolumeP = {false};
            sliderVolume.valueProperty().addListener((observable, oldValue, newValue) -> {
                if(!chagingVolumeP[0] && muted[0]){
                    muted[0] = false;
                }
                audioPlayerService.setVolume(newValue.doubleValue()/100);

            });

            muteButton.setOnAction(e -> {

                if(!muted[0]){
                    previousVolume[0] = sliderVolume.getValue()/100;
                    chagingVolumeP[0] = true;
                    sliderVolume.setValue(0);
                    chagingVolumeP[0] = false;
                    muted[0] = true;
                } else {
                    chagingVolumeP[0] = true;
                    sliderVolume.setValue(previousVolume[0]*100);
                    chagingVolumeP[0] = false;
                    muted[0] = false;
                }
            });

            HBox controles = new HBox(
                    btnPlay,
                    btnStop,
                    btnPause,
                    sliderVolume,
                    muteButton
            );
            controles.setStyle(
                    "-fx-background-color: #213056;"
            );
            controles.setPadding(new Insets(10));
            controles.setSpacing(20);
            controles.setAlignment(Pos.CENTER);
            VBox barraInferior = new VBox(
                    timeConteiner,
                    progressSlider,
                    controles
            );
            barraInferior.setStyle(
                    "-fx-background-color: #213056 ;"
            );
            barraInferior.setAlignment(Pos.CENTER);
            barraInferior.setSpacing(20);
            barraInferior.setPadding(new Insets(10));

            borderPane.setBottom(barraInferior);


            btnPlay.setOnAction(e -> {
               Song song = listView.getSelectionModel().getSelectedItem();
               playerController.play(song);
            });
            btnStop.setOnAction(e -> {
               playerController.stop();
            });
            btnPause.setOnAction(e -> {
                playerController.pause();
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


