package gui;
import business.Cafe;
import business.CafeModel;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class CafeControl {
	private CafeModel cafeModel;
	private CafeView cafeView;
	
	public CafeControl(Stage primaryStage){
    	this.cafeModel = new CafeModel();
    	this.cafeView = new CafeView(this, primaryStage, cafeModel);
    }
	
	public void leseAusDatei(String typ) {
    	try {
      		if("csv".equals(typ)){
      				cafeModel.leseAusDatei(typ);
      	  			cafeView.zeigeInformationsfensterAn(
      	  	   			"Das Cafe wurde gelesen!");
      		}
       		else{
       			cafeView.zeigeInformationsfensterAn(
	   				"Noch nicht implementiert!");
	   		}
		}
		catch(IOException exc){
			cafeView.zeigeFehlermeldungsfensterAn(
				"IOException beim Lesen!");
		}
		catch(Exception exc){
			cafeView.zeigeFehlermeldungsfensterAn(
				"Unbekannter Fehler beim Lesen!");
		}
	}
		
	public void schreibeCafesInCsvDatei()  {
		try {
			cafeModel.schreibeCafesInCsvDatei();
			cafeView.zeigeInformationsfensterAn(
	   			"Die Cafes wurden gespeichert!");
		}	
		catch(IOException exc){
			cafeView.zeigeFehlermeldungsfensterAn(
				"IOException beim Speichern!");
		}
		catch(Exception exc){
			cafeView.zeigeFehlermeldungsfensterAn(
				"Unbekannter Fehler beim Speichern!");
		}
	}
	
	
	
	
}
