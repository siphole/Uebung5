package h2;

public class H2_main {
    public static void main(String[] args) {
        int n = 18769420;
        int digits = 0;
        int[] a = new int[9];
        int i = a.length - 1;
        
        // Sonderfall n = 0
        if (n == 0) {
            digits = 1;
            a[i] = 0;
        } else {
        	// digits
        	// Trick: Wenn m < 10, wird es (da Integer) 
        	// beim Teilen zu einer 0,x Zahl, also von Java als 0 angesehen
        	int m = n;
        	while (m != 0) {
        		digits++;
        		m = m / 10;
        	}

        	// Array a
        	while (n != 0) {
        		a[i] = n % 10;
        		n = n / 10;
        		i--;
        	}
        }

        for (int j = 0; j < a.length; j++) {
            System.out.print(a[j]);
            if (j < a.length - 1) System.out.print(", ");
        }

        System.out.println("\nAnzahl Ziffern: " + digits);
    }
}
    
