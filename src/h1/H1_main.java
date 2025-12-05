package h1;

public class H1_main {
	
	
	public class Zahl {
	
		boolean even = true;
		boolean small = true;
		boolean positive = true;
		int num = 1;
		
		
		
		public void setEven() {
			
			if (num % 2 == 0) {even = true;}
			else {even = false;}
		}
		
		
		public void setSmall() {
			
			if (num > 100) {
				small = false;}
			else {small = true;}
				}
		
		
		public void setPositive() {
			
			
			if (num > 0) {positive = true;}
			
			else {positive = false;}	
	}
		public void Ausgabe() {
		
		System.out.println ("Gerade = " + even + 
				           "KLeiner als 100 = "  + small + 
				           "Positiv = " +  positive );
		}
	}
}