
/**
 * Beschreiben Sie hier die Klasse würfel.
 * testwürfel :)
 * @author (Julian und Johanna) 
 * @version (eine Versionsnummer oder ein Datum)
 */

public class Wuerfel {
    private int letzterWurf;
    public int werfen() {       
        letzterWurf = (int)(Math.random() * 6) + 1;
        
        
        return letzterWurf;
    }
    
}