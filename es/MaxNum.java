package es;

public class MaxNum {
    public static void main(String[] args) {
        int[] numbers={5,6,7,90,26,76};
        int max = numbers[0];
        for(int i = 0; i < numbers.length; i++ ){
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        System.out.println("Il numero piu grande e': " + max);
    }
}
