package es;

public class Average {
    public static int average(int[] array) {
        int average = 0;
        for (int i = 0; i < array.length; i++) {
            average += array[i];
        }
        return average / array.length;
    }
    public static int averagePar(int[] array) {
        int sumPar = 0;
        int countPar = 0;
        for(int i = 0; i < array.length; i++){
            if ( array[i] % 2 == 0) {
            sumPar += array[i];
            countPar++;
            }
        }
        if (countPar == 0) {
            return 0;
        }
        return sumPar / countPar;
    }
    public static int averageOdd(int[] array) {
        int sumOdd = 0;
        int countOdd = 0;
        for(int i = 0; i < array.length; i++){
            if ( array[i] % 2 == 1) {
            sumOdd += array[i];
            countOdd++;
            }
        }
        if (countOdd == 0) {
            return 0;
        }
        return sumOdd / countOdd;
    }
    public static void main(String[] args) {

        int[] numbers={5,20,32,40,7};
        System.out.println(average(numbers));
        System.out.println(averagePar(numbers));
        System.out.println(averageOdd(numbers));


    }

}
