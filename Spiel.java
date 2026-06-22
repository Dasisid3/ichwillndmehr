
/**
 * Beschreiben Sie hier die Klasse Spiel.
 * 
 * @author (Ihr Name) 
 * @version (eine Versionsnummer oder ein Datum)
 */
public class Spiel extends Ereignisbehandlung
{
    Spielfeld feld;
    Spielfigur[] goldenen, grünen, blauen, bordeauxen;
    int buffer;
    Rechteck klick;
    public Spiel()
    {
        super();//Diesen Befehl braucht es immer!
        feld = new Spielfeld();
        goldenen = new Spielfigur[4];
        grünen = new Spielfigur[4];
        blauen = new Spielfigur[4];
        bordeauxen = new Spielfigur[4];
        
            grünen[0] = new Spielfigur(27,27,"grün");
            grünen[1] = new Spielfigur(27+50,27,"grün");
            grünen[2] = new Spielfigur(27,27+50,"grün");
            grünen[3] = new Spielfigur(27+50,27+50,"grün"); 
            
            goldenen[0] = new Spielfigur(577,27,"gold");
            goldenen[1] = new Spielfigur(27+600,27,"gold");
            goldenen[2] = new Spielfigur(577,27+50,"gold");
            goldenen[3] = new Spielfigur(27+600,27+50,"gold");
        
            blauen[0] = new Spielfigur(27,27+450,"pew");
            blauen[1] = new Spielfigur(27+50,27+450,"pew");
            blauen[2] = new Spielfigur(27,27+500,"pew");
            blauen[3] = new Spielfigur(27+50,27+500,"pew"); 
          
            bordeauxen[0] = new Spielfigur(577,27+450,"dunkelpink");
            bordeauxen[1] = new Spielfigur(27+600,27+450,"dunkelpink");
            bordeauxen[2] = new Spielfigur(577,27+500,"dunkelpink");
            bordeauxen[3] = new Spielfigur(27+600,27+500,"dunkelpink");
        buffer = 0;
    }

    @Override 
    void TasteGedrückt(char taste)
     {
                
    }

    @Override
    void SonderTasteGedrückt(int taste)
    {
    }

    @Override
    void TaktImpulsAusführen()
    {
        if(buffer == 1)
        {
            buffer = 0;
        }
        else
        {
            klick.Entfernen();
        }
    }
    
    @Override
    void MausGeklickt(int x, int y, int anzahl)
     {
        //Für Mausklicks. x und y sind Koordinaten des Klicks
        klick = new Rechteck();
        klick.GrößeSetzen(1, 1);
        klick.PositionSetzen(x, y);
        klick.FarbeSetzen("schwarz");
        buffer = 1;
        
    }
    
    
}