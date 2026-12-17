package fabrikmethode;

import java.io.IOException;

	public abstract class AmmiReaderCreator {

	    public abstract AmmiReaderProduct factoryMethod(
	        String typ) throws IOException;
	}
