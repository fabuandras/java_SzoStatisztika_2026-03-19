import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FeladatokTest {

    static String[] szavak;
    SzavakModell modell;

    @BeforeAll
    static void feltolt() {
        szavak = new String[]{
                "a",
                "szobában",
                "van",
                "egy",
                "asztal",
                "két",
                "székkel",
                "és",
                "két",
                "számítógéppel"
        };
    }

    @BeforeEach
    void setUp() {
        modell = new SzavakModell(szavak);
    }

    @Test
    void szoDb() {
        assertEquals(10, modell.szoDb());
    }

    @Test
    void leghosszabbSzo() {
        assertEquals("számítógéppel", modell.leghosszabbSzo());
    }

    @Test
    void eBetusSzavakDb() {
        assertEquals(3, modell.eBetusSzavakDb());
    }

    @Test
    void eBetuDb() {
        assertEquals(3, modell.eBetuDb());
    }

    @Test
    void betuCsere() {
        assertEquals("lsztaa", modell.betuCsere("asztal"));
    }

    @Test
    void vanEgyformaSzo() {
        assertTrue(modell.vanEgyformaSzo());
    }

    @Test
    void betuDbAdottSzoban() {
        assertDoesNotThrow(() -> modell.betuDbAdottSzoban("asztal"));
    }

    @Test
    void betuDbTeljesSzovegben() {
        assertDoesNotThrow(() -> modell.betuDbTeljesSzovegben());
    }
}