
//import gui.GetraenkemarktAnwendungssystem;
import gui.guiWarenuebersicht.WarenuebersichtControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		new GetraenkemarktControl(primaryStage);
		Stage warenuebersichtStage = new Stage();
		new WarenuebersichtControl(warenuebersichtStage);
	}	
	
	public static void main(String[] args){
		launch(args);
	}
}
