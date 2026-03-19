import java.util.HashMap;
import java.util.Map;

public class SzavakModell {
    private String[] szavak;

    public SzavakModell(String[] szavak) {
        this.szavak = szavak;
    }

    // 1.feladat: Hány szó van?
    public int szoDb() {
        return szavak.length;
    }

    // 2. feladat: Leghosszabb szó?
    public String leghosszabbSzo() {

        String leghosszabb = szavak[0];

        for (int i = 1; i < szavak.length; i++) {
            if (szavak[i].length() > leghosszabb.length()) {
                leghosszabb = szavak[i];
            }
        }
        return leghosszabb;
    }

    // 3. feladat: a) Hány szóban van "e"?
    public int eBetusSzavakDb() {

        int db = 0;

        for (int i = 0; i < szavak.length; i++) {
            if (szavak[i].contains("e")) {
                db++;
            }
        }
        return db;
    }

    // 3. feladat: b) Hány db "e" betű van?
    public int eBetuDb() {

        int db = 0;

        for (int i = 0; i < szavak.length; i++) {
            String szo = szavak[i];
            for (int j = 0; j < szo.length(); j++) {
                if (szo.charAt(j) == 'e' || szo.charAt(j) == 'E') {
                    db++;
                }
            }
        }
        return db;
    }

    // 4. feladat: 1 szó első utolsó betű csere?
    public String betuCsere(String szo) {

        if (szo.length() < 2) {
            return szo;
        }

        char elso = szo.charAt(0);
        char utolso = szo.charAt(szo.length() - 1);

        String kozep = szo.substring(1, szo.length() - 1);

        return utolso + kozep + elso;
    }

    // 5. feladat: Van egyforma szó?
    public boolean vanEgyformaSzo() {

        for (int i = 0; i < szavak.length; i++) {
            for (int j = i + 1; j < szavak.length; j++) {
                if (szavak[i].equals(szavak[j])) {
                    return true;
                }
            }
        }
        return false;
    }

    // 6. feladat: a) Melyik betűből mennyi - adott szóban
    public void betuDbAdottSzoban(String szo) {

        Map<Character, Integer> db = new HashMap<>();

        for (int i = 0; i < szo.length(); i++) {
            char c = szo.charAt(i);
            if (db.containsKey(c)) {
                db.put(c, db.get(c) + 1);
            } else {
                db.put(c, 1);
            }
        }

        Object[] betuk = db.keySet().toArray();

        for (int i = 0; i < betuk.length; i++) {
            char c = (char) betuk[i];
            System.out.println(c + " = " + db.get(c));
        }
    }

    // 6. feladat: b) Melyik betűből mennyi - teljes szövegben
    public void betuDbTeljesSzovegben() {

        Map<Character, Integer> db = new HashMap<>();

        for (int i = 0; i < szavak.length; i++) {

            String szo = szavak[i];

            for (int j = 0; j < szo.length(); j++) {
                char c = szo.charAt(j);
                if (db.containsKey(c)) {
                    db.put(c, db.get(c) + 1);
                } else {
                    db.put(c, 1);
                }
            }
        }

        Object[] betuk = db.keySet().toArray();

        for (int i = 0; i < betuk.length; i++) {
            char c = (char) betuk[i];
            System.out.println(c + " = " + db.get(c));
        }
    }
}
