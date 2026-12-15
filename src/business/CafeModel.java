package business;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

import fabrikmethode.*;
import ownUtil.Observable;
import ownUtil.Observer;

public class CafeModel implements Observable {

    private Cafe cafe;
    
    private static CafeModel theInstance;
    public Set<Observer> observers;

    private CafeModel() {
    	observers = new HashSet<>();
    }
    
    public static CafeModel getInstance() {

        if (theInstance == null) {
            theInstance = new CafeModel();
        }

        return theInstance;
    }

    public void leseAusDatei(String typ)
            throws IOException {

        AmmiReaderCreator creator =
            new ConcreteReaderCreator();

        AmmiReaderProduct reader =
            creator.factoryMethod(typ);

        String[] zeile = reader.leseAusDatei();

        this.cafe = new Cafe(
            zeile[0],
            zeile[1],
            zeile[2],
            zeile[3],
            zeile[4].split("_"));

        reader.schliesseDatei();
        notifyObserver();
    }

    public void schreibeCafesInCsvDatei()
            throws IOException {

        BufferedWriter aus =
            new BufferedWriter(
                new FileWriter("cafesAusgabe.csv", true));

        aus.write(this.cafe.gibCafeZurueck(';'));
        aus.close();
    }

    public Cafe getCafe() {
        return cafe;
    }

    public void setCafe(Cafe cafe) {
        this.cafe = cafe;
        notifyObserver();
    }

	@Override
	public void addObserver(Observer obs) {
		// TODO Auto-generated method stub
		observers.add(obs);
	}

	@Override
	public void removeObserver(Observer obs) {
		// TODO Auto-generated method stub
		observers.remove(obs);
	}

	@Override
	public void notifyObserver() {
		// TODO Auto-generated method stub
		for(Observer obs: observers) {
			obs.update();
		}
	}
}