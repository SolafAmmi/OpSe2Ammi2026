package fabrikmethode;



import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ConcreteCsvReaderProduct
        extends AmmiReaderProduct {

    private BufferedReader ein;

    public ConcreteCsvReaderProduct()
            throws IOException {

        this.ein = new BufferedReader(
            new FileReader("Cafe.csv"));
    }

    @Override
    public String[] leseAusDatei()
            throws IOException {

        return ein.readLine().split(";");
    }

    @Override
    public void schliesseDatei()
            throws IOException {

        ein.close();
    }
}


