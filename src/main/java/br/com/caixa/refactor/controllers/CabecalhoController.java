package br.com.caixa.refactor.controllers;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.util.Duration;

public class CabecalhoController {
	
	private static final String NAME = System.getProperty("user.name");
	private static final String PATTERN_DATE_TIME = "dd/MM/yyyy - HH:mm:ss";
	
	@FXML
	private Label lblHora;
	@FXML
	private Label lblUsuario;
	
	@FXML
	public void initialize() {
		
		lblUsuario.setText(NAME);
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(PATTERN_DATE_TIME);
		
		Timeline timeline = new Timeline(
				new KeyFrame(Duration.seconds(0), e -> {
					lblHora.setText(LocalDateTime.now().format(formatter));
				}), new KeyFrame(Duration.seconds(1))
				);
		
		timeline.setCycleCount(Animation.INDEFINITE);
		timeline.play();
	}
	

}
