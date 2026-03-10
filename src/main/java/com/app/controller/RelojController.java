package com.app.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.util.Duration;

public class RelojController {
  public static void startClock(Label lblHora, Label lblFecha) {
    Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
      LocalDateTime now = LocalDateTime.now();
      lblHora.setText(now.format(DateTimeFormatter.ofPattern("HH:mm:ss")));
      lblFecha.setText(now.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
    }));
    timeline.setCycleCount(Animation.INDEFINITE);
    timeline.play();
  }
}
