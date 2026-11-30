import java.io.IOException;

import business.GetraenkemarktModel;
import javafx.stage.Stage;
import ownUtil.ObserverVonDrees;

public class GetraenkemarktControl implements ObserverVonDrees{
	private GetraenkemarktView getrView;
	private GetraenkemarktModel getrModel;

	public GetraenkemarktControl(Stage primaryStage) {
		this.getrModel = GetraenkemarktModel.getInstance();
		this.getrView = new GetraenkemarktView(this, this.getrModel, primaryStage);
		this.getrModel.addObserverVonDrees(this);
	}

	public void leseAusDatei(String typ) {
		try {
			this.getrModel.leseAusDatei(typ);
			this.getrView.zeigeInformationsfensterAn("Das Getraenk wurde gelesen!");
			
		} catch (IOException exc) {
			this.getrView.zeigeFehlermeldungsfensterAn("IOException beim Lesen!");
		} catch (Exception exc) {
			this.getrView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Lesen!");
		}
	}

	public void schreibeGetraenkeInCsvDatei() {
		try {
			this.getrModel.schreibeGetraenkeInCsvDatei();
			this.getrView.zeigeInformationsfensterAn("Die Getraenke wurden gespeichert!");
		} catch (IOException exc) {
			this.getrView.zeigeFehlermeldungsfensterAn("IOException beim Speichern!");
		} catch (Exception exc) {
			this.getrView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Speichern!");
		}
	}

	@Override
	public void updateVonDrees() {
		this.getrView.zeigeGetraenkeAn();
		
	}
}