package h3;

public class H3_main {

	public static void main(String[] args) {
		
		int[][] einheiten = new int[2][15];
        einheiten[0] = new int[] {50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1};
        // Die zweite Zeile ist bereits automatisch mit 0 initialisiert
        int input = 6279;
        
        for (int i = 0; i < einheiten[0].length; i++) {
            int counter = 0;
            while (input >= einheiten[0][i]) {
                input -= einheiten[0][i];
                counter++;
            }
            einheiten[1][i] = counter;
        }

        // Testausgabe
        for (int t = 0; t < einheiten.length; t++) {
            for (int p = 0; p < einheiten[t].length; p++) {
                System.out.print(einheiten[t][p] + " ");
            }
            System.out.println();
        }
    }
}
