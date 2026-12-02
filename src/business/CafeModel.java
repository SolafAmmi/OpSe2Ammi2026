package business;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import fabrikmethode.*;

public class CafeModel {

    private Cafe cafe;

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
    }
}