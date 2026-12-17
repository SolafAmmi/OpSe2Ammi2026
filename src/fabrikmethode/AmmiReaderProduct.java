package fabrikmethode;

import java.io.IOException;

public abstract class AmmiReaderProduct {

    public abstract String[] leseAusDatei()
        throws IOException;

    public abstract void schliesseDatei()
        throws IOException;
}