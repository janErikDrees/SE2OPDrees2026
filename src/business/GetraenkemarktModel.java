package business;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Vector;

import fileCreatorsDrees.*;
import ownUtil.ObservableVonDrees;
import ownUtil.ObserverVonDrees;

public class GetraenkemarktModel implements ObservableVonDrees{
	private Getraenk getraenk;
	private static final GetraenkemarktModel INSTANCE = new GetraenkemarktModel();
	
	private Vector<ObserverVonDrees> observers = new Vector<ObserverVonDrees>();

	private GetraenkemarktModel() {
	}
	
	public static GetraenkemarktModel getInstance() {
		return INSTANCE;
	}

	public Getraenk getGetraenk() {
		return this.getraenk;
	}

	public void setGetraenk(Getraenk getraenk) {
		this.getraenk = getraenk;
		notifyObserversVonDrees();
	}

	public void leseAusDatei(String typ) throws IOException {
		ReaderProductDrees produkt;
		ReaderCreatorDrees creator;
		if (typ == "csv") {
			creator = new ReaderCsvCreator();
		} else {
			creator = new ReaderTxtCreator();
		}
		produkt = creator.fabrikmethode();
		String[] einlese = produkt.leseAusDatei();
		this.getraenk = new Getraenk(einlese[0], Float.parseFloat(einlese[1]), Float.parseFloat(einlese[2]), einlese[3], einlese[4].split("_"));
		produkt.schliesseDatei();
		notifyObserversVonDrees();
		
	}

	public void schreibeGetraenkeInCsvDatei() throws IOException {
		BufferedWriter aus = new BufferedWriter(new FileWriter("GetraenkeAusgabe.csv", true));
		aus.write(this.getraenk.gibGetraenkZurueck(';'));
		aus.close();
	}

	@Override
	public void addObserverVonDrees(ObserverVonDrees obs) {
		observers.addElement(obs);
		
	}

	@Override
	public void removeObserverVonDrees(ObserverVonDrees obs) {
		observers.removeElement(obs);
		
	}

	@Override
	public void notifyObserversVonDrees() {
		for (ObserverVonDrees obs  : observers) {
			obs.updateVonDrees();
		}
	}
}