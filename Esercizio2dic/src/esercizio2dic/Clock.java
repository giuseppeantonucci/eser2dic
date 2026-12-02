package esercizio2dic;

public class Clock {

	    public int oraCorrente = 1200;

	    public void mostraPeriodoGiornata() {

	        if(oraCorrente < 0 || oraCorrente > 2359 || oraCorrente % 100 > 59)
	        {
	            System.out.println("Orario non valido");
	        }
	        else if(oraCorrente >= 600 && oraCorrente < 1200)
	        {
	            System.out.println("Mattina");
	        }
	        else if(oraCorrente >= 1200 && oraCorrente < 1800)
	        {
	            System.out.println("Pomeriggio");
	        }
	        else if(oraCorrente >= 1800 && oraCorrente < 2300)
	        {
	            System.out.println("Sera");
	        }
	        else
	        {
	            System.out.println("Notte");
	        }
	    }
	}
