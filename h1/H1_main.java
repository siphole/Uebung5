package h1;

public class H1_main {
	public static void main(String[] args) {
		int myArray[] = {4,2,3,4,1};
		int myArrayreversed[] = new int[myArray.length];
		
		int j = 0;
		for(int i = myArray.length - 1; i >= 0 ; i--) {
			myArrayreversed[j] = myArray[i];
			j++;
		}
		// Array ausgeben
        for (int i = 0; i < myArrayreversed.length; i++) {
            System.out.print(myArrayreversed[i]);
            if (i < myArrayreversed.length - 1) {
                System.out.print(", ");
            }
        }
	}
}

