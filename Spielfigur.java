
/**
 * Beschreiben Sie hier die Klasse Spielfigur.
 * 
 * @author (julian und johanna) 
 * @version (ka bro)
 */
public class Spielfigur  {
    public int px, py;    
    public Kreis kreis;   
    
    public Spielfigur(int startX, int startY, String farbe) {
        kreis = new Kreis();
        kreis.RadiusSetzen(14); 
        kreis.FarbeSetzen(farbe);
        setzePosition(startX, startY);
    }
    
    public void setzePosition(int x, int y) {
        this.px = x;
        this.py = y;
        kreis.PositionSetzen(x, y);
        kreis.GanzNachVornBringen();
    }
    
    void wurdeGeklickt()
    {
        
    }
}
// wer das liest, kann lesen :)