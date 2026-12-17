package main;

import gui.guiCafe.CafeControl;
import gui.guiGastronomien.*;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		new CafeControl(primaryStage);
		Stage stage = new Stage();
		new GastronomienControl(stage);
	}	
	
	public static void main(String[] args){
		launch(args);
	}
}

/* Spunt,Dortmund,Cafe,nein,Capuccino,Espresoo,Cafe creme*/




