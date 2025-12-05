package h2;

import java.util.Arrays;

public class H2_main {

	
	public static int[] change(int[] a,int [] b,int start,int end)
	
	{
		
		if (end > start && !Arrays.equals(a, b))
		{
			
			
			return Arrays.copyOf(a, a.length);
		}
			
		
		else if(end > start && Arrays.equals(a, b)) {
			
			Arrays.sort(a);
			
			return Arrays.copyOfRange(a, start, end);
			
		}
		else {
			
			return new int [0];
		}
	}
		public static void main(String[] args) {
	    
	        System.out.println("Die Methode 'change' wurde implementiert.");
	    }
	}

	
	



