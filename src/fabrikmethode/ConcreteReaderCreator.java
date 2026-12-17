package fabrikmethode;


	import java.io.IOException;

	public class ConcreteReaderCreator
	        extends AmmiReaderCreator {

	    @Override
	    public AmmiReaderProduct factoryMethod(String typ)
	            throws IOException {

	        if ("csv".equals(typ)) {

	            return new ConcreteCsvReaderProduct();

	        } else if ("txt".equals(typ)) {

	            return new ConcreteTxtReaderProduct();

	        } else {

	            throw new IOException("Unbekannter Dateityp");
	        }
	    }
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

