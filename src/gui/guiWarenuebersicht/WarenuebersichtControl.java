package gui.guiWarenuebersicht;
import business.GetraenkemarktModel;
import javafx.stage.Stage;
import ownUtil.ObserverVonDrees;

public class WarenuebersichtControl implements ObserverVonDrees{	
	private WarenuebersichtView warenuebersichtView;
	private GetraenkemarktModel getraenkemarktModel;
	public WarenuebersichtControl(Stage primaryStage){
 		this.getraenkemarktModel = GetraenkemarktModel.getInstance(); 		
		this.warenuebersichtView = new WarenuebersichtView(this, primaryStage, getraenkemarktModel);
		this.getraenkemarktModel.addObserverVonDrees(this);
	}
	@Override
	public void updateVonDrees() {
		this.warenuebersichtView.zeigeGetraenkeAn();
		
	}
}
