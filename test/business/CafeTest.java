package business;

	import static org.junit.jupiter.api.Assertions.*; import org.junit.jupiter.api.Test;

	class CafeTest {

	@Test
	void test() {
	    Cafe cafe = new Cafe(
	        "Spunt",
	        "Dortmund",
	        "Cafe ",
	        "false",
	        new String[]{"Cappuccino", "Espresso","Cafe Americano"}
	    );

	    assertTrue(() -> cafe.getName().equals("Spunt"));
	}

	@Test
	void test2() {
	    Throwable exc = assertThrows(IllegalArgumentException.class,
	        () -> new Cafe(
	            "Spunt",
	            "Dortmund",
	            "Cafe",
	            "false",
	            null
	        )
	    );
	}
}	
