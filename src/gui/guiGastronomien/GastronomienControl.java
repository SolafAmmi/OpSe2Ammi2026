package gui.guiGastronomien;

import business.CafeModel;
import javafx.stage.Stage;
import ownUtil.Observer;

public class GastronomienControl {
	
	private GastronomienView
		gastronomienView;
	private CafeModel cafesModel;
	
	
	public GastronomienControl(Stage primaryStage){
		this.cafesModel = CafeModel.getInstance(); 		
	this.gastronomienView 
	 	= new GastronomienView(this, primaryStage,
		cafesModel);
	
}



}
