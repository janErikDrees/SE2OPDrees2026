import static org.junit.jupiter.api.Assertions.*;

import java.util.function.BooleanSupplier;

import org.junit.jupiter.api.Test;

import business.Getraenk;

class GetraenkTest {

	@Test
	void test() {
		//fail("Not yet implemented");
		
		Getraenk getraenk = new Getraenk("56783", 14, 15, "nein", new String[]{"Dose"});
		BooleanSupplier bs = () -> getraenk.getArtikelnummer().equals("56783");
		assertTrue(bs);
	}
	@Test
	void testException() {
		assertThrows(IllegalArgumentException.class, () -> {
			Getraenk getraenk = new Getraenk("56783", 14, 15, "nein", null);
		});
	}

}
//Testfall: 56783, 14, 15, nein, Dose
