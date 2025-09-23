package es;

public class PrintPar {

    public static void GetPar(int[] array) {
        for (int i = 0; i < array.length; i++) {
            if (i % 2 == 0) {  // controllo indice pari
                System.out.println(array[i]);
            }
        }
    }

    public static void main(String[] args) {
        int[] numbers = {50, 20, 32, 40, 7};
        GetPar(numbers);  // non serve System.out.println perché PrintPar già stampa
    }
}
