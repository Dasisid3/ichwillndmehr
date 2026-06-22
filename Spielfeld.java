
/**
 * Beschreiben Sie hier die Klasse Spielfeld.
 * 
 * @author (Ihr Name) 
 * @version (eine Versionsnummer oder ein Datum)
 */
public class Spielfeld
{

    Rechteck r1;
    
    Spielfeld()
    {
        r1 = new Rechteck();
        r1.FarbeSetzen("süsespink");
        r1.PositionSetzen(0,0);
        r1.GrößeSetzen(800,600);
        
        Kreis k1 = new Kreis();
        k1.FarbeSetzen("grün");
        k1.RadiusSetzen(23);
        k1.PositionSetzen(4+23, 4+23);
        
        Kreis k10 = new Kreis();
        k10.FarbeSetzen("mintgruen");
        k10.RadiusSetzen(23);
        k10.PositionSetzen(54+23, 4+23);
        
        Kreis k11 = new Kreis();
        k11.FarbeSetzen("mintgruen");
        k11.RadiusSetzen(23);
        k11.PositionSetzen(4+23, 54+23);
        
        Kreis k12 = new Kreis();
        k12.FarbeSetzen("mintgruen");
        k12.RadiusSetzen(23);
        k12.PositionSetzen(4+23, 4+23);
        
        Kreis k13 = new Kreis();
        k13.FarbeSetzen("mintgruen");
        k13.RadiusSetzen(23);
        k13.PositionSetzen(54+23, 54+23);
        
        
        Kreis k14 = new Kreis();
        k14.FarbeSetzen("gelb");
        k14.RadiusSetzen(23);
        k14.PositionSetzen(554+23, 4+23);
        
        Kreis k15 = new Kreis();
        k15.FarbeSetzen("gelb");
        k15.RadiusSetzen(23);
        k15.PositionSetzen(554+23, 54+23);
        
        Kreis k16 = new Kreis();
        k16.FarbeSetzen("gelb");
        k16.RadiusSetzen(23);
        k16.PositionSetzen(604+23, 4+23);
        
        Kreis k17 = new Kreis();
        k17.FarbeSetzen("gelb");
        k17.RadiusSetzen(23);
        k17.PositionSetzen(604+23, 54+23);
        
        
            Kreis k18 = new Kreis();
        k18.FarbeSetzen("pink");
        k18.RadiusSetzen(23);
        k18.PositionSetzen(554+23, 454+23);
        
        Kreis k19 = new Kreis();
        k19.FarbeSetzen("pink");
        k19.RadiusSetzen(23);
        k19.PositionSetzen(554+23, 504+23);
        
        Kreis k20 = new Kreis();
        k20.FarbeSetzen("pink");
        k20.RadiusSetzen(23);
        k20.PositionSetzen(604+23, 454+23);
        
        Kreis k21 = new Kreis();
        k21.FarbeSetzen("pink");
        k21.RadiusSetzen(23);
        k21.PositionSetzen(604+23, 504+23);
        
        
         Kreis k22 = new Kreis();
        k22.FarbeSetzen("babyblau");
        k22.RadiusSetzen(23);
        k22.PositionSetzen(4+23, 454+23);
        
        Kreis k23 = new Kreis();
        k23.FarbeSetzen("babyblau");
        k23.RadiusSetzen(23);
        k23.PositionSetzen(4+23, 504+23);
        
        Kreis k24 = new Kreis();
        k24.FarbeSetzen("babyblau");
        k24.RadiusSetzen(23);
        k24.PositionSetzen(54+23, 454+23);
        
        Kreis k25 = new Kreis();
        k25.FarbeSetzen("babyblau");
        k25.RadiusSetzen(23);
        k25.PositionSetzen(54+23, 504+23);
        // eckhaus gelb
        Kreis k6 = new Kreis();
        k6.FarbeSetzen("Gelb");
        k6.RadiusSetzen(23);
        k6.PositionSetzen(354+23, 4+23);
        
        Kreis k7 = new Kreis();
        k7.FarbeSetzen("mintgruen");
        k7.RadiusSetzen(23);
        k7.PositionSetzen(54+23, 204+23);
        
        Kreis k8 = new Kreis();
        k8.FarbeSetzen("babyblau");
        k8.RadiusSetzen(23);
        k8.PositionSetzen(254+23, 504+23);
        
        Kreis k9 = new Kreis();
        k9.FarbeSetzen("pink");
        k9.RadiusSetzen(23);
        k9.PositionSetzen(554+23, 304+23);



        for(int i = 0; i < 5; i=i+1)
        {
            Kreis k = new Kreis();
            k.FarbeSetzen("Weiß");
            k.RadiusSetzen(23);
            k.PositionSetzen(4+23+5*50, 50*i+4+23);
        }
        // 5 punkte reihe senkrecht links oben
        for(int i = 0; i < 4; i=i+1)
        {
            Kreis k = new Kreis();
            k.FarbeSetzen("Weiß");
            k.RadiusSetzen(23);
            k.PositionSetzen(4+23+5*50, 50*i+304+23);
        }
        // 5 punkte reihe senkrecht links unten
        for(int i = 0; i < 5; i=i+1)
        {
            Kreis k = new Kreis();
            k.FarbeSetzen("Weiß");
            k.RadiusSetzen(23);
            k.PositionSetzen(4+23+7*50, 50*i+304+23);
        }
        // 5 punkte reihe senkrecht rechts unten
        for(int i = 0; i < 4; i=i+1)
        {
            Kreis k = new Kreis();
            k.FarbeSetzen("Weiß");
            k.RadiusSetzen(23);
            k.PositionSetzen(4+23+7*50, 50*i+54+23);
        }
        // 5 punkte reihe senkrecht rechts oben
        for(int i = 0; i < 4; i=i+1)
        {
            Kreis k = new Kreis();
            k.FarbeSetzen("Weiß");
            k.RadiusSetzen(23);
            k.PositionSetzen(50*i+54+23, 54+23+5*50);
        }
        // 4 punkte reihe waagerecht links unten
        for(int i = 0; i < 3; i=i+1)
        {
            Kreis k = new Kreis();
            k.FarbeSetzen("Weiß");
            k.RadiusSetzen(23);
            k.PositionSetzen(50*i+104+23, -46+23+5*50);
        }
        // 4 punkte reihe waagerecht links oben
        for(int i = 0; i < 4; i=i+1)
        {
            Kreis k = new Kreis();
            k.FarbeSetzen("Weiß");
            k.RadiusSetzen(23);
            k.PositionSetzen(50*i+354+23, 54+23+5*50);
        }
        // 4 punkte reihe waagerecht rechts unten
        for(int i = 0; i < 4; i=i+1)
        {
            Kreis k = new Kreis();
            k.FarbeSetzen("Weiß");
            k.RadiusSetzen(23);
            k.PositionSetzen(50*i+404+23, -46+23+5*50);
        }
        // 4 punkte reihe waagerecht rechts oben
        Kreis k2 = new Kreis();
        k2.FarbeSetzen("Weiß");
        k2.RadiusSetzen(23);
        k2.PositionSetzen(304+23, 4+23);
        //einzelner punkt oben mitte
        Kreis k3 = new Kreis();
        k3.FarbeSetzen("Weiß");
        k3.RadiusSetzen(23);
        k3.PositionSetzen(54+23, 254+23);
        
        Kreis k4 = new Kreis();
        k4.FarbeSetzen("Weiß");
        k4.RadiusSetzen(23);
        k4.PositionSetzen(304+23, 504+23);
        
        Kreis k5 = new Kreis();
        k5.FarbeSetzen("Weiß");
        k5.RadiusSetzen(23);
        k5.PositionSetzen(554+23, 254+23);
        
        for(int i = 0; i < 4; i=i+1)
        {
            Kreis k = new Kreis();
            k.FarbeSetzen("Gelb");
            k.RadiusSetzen(23);
            k.PositionSetzen(4+23+6*50, 50*i+54+23);
        }
        //immer 50er schritte +4
        
        for(int i = 0; i < 4; i=i+1)
        {
            Kreis k = new Kreis();
            k.FarbeSetzen("babyblau");
            k.RadiusSetzen(23);
            k.PositionSetzen(4+23+6*50, 50*i+304+23);
        }
        
        for(int i = 0; i < 4; i=i+1)
        {
            Kreis k = new Kreis();
            k.FarbeSetzen("mintgruen");
            k.RadiusSetzen(23);
            k.PositionSetzen(50*i+104+23, -46+23+6*50);
        }
        
        for(int i = 0; i < 4; i=i+1)
        {
            Kreis k = new Kreis();
            k.FarbeSetzen("pink");
            k.RadiusSetzen(23);
            k.PositionSetzen(50*i+354+23, -46+23+6*50);
        }
}
}

