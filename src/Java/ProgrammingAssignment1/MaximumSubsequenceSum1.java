package ProgrammingAssignment1;
import java.util.Random;

public class Algorithm1 {

    public static int[] maxSubSum1(int[] a) {
        final int MIN_VALUE = -2147483648;
        int maxSum = MIN_VALUE;
        int leftBound = -1;
        int rightBound = -1;

        for(int i = 0; i < a.length; i++){
            for(int j = i; j < a.length; j++){
                int thisSum = 0;
                for(int k = i; k <= j; k++){
                    thisSum += a[k];
                }
                if(thisSum > maxSum){
                    maxSum = thisSum;
                    leftBound = i; //record leftBound from i
                    rightBound = j; //record rightBound from j
                }
            }
        }

        int[] result = {maxSum, leftBound, rightBound}; //instead of one int, return int[] with three values

        return result;
    }

    public static void main(String[] args) {
        int[] a = new int[100];
        int[] b = new int[100];

        //generate two random data sets of size 100 with both negative and positive integers
        Random random = new Random();
        for (int i = 0; i < a.length; i++) {
            a[i] = random.nextInt(-50, 51);
            b[i] = random.nextInt(-50, 51);
        }

        //Track CPU time for each function call
        long Start1 = System.nanoTime();
        int[] result = maxSubSum1(a);
        long End1 = System.nanoTime();

        long Start2 = System.nanoTime();
        int[] result2 = maxSubSum1(b);
        long End2 = System.nanoTime();

        //Total CPU time
        long CPUTime = (End2 - Start2) + (End1 - Start1);

        System.out.println("Algorithm #1");
        System.out.println("Max Subsequence Sum For int[] a: " + result[0]);
        System.out.println("Boundary Indices (inclusive): " + result[1] + " - " + result[2]);
        System.out.println("CPU Time: " + (End1 - Start1) + " ns");
        System.out.println("---------------------------------");
        System.out.println("Max Subsequence Sum For int[] b: " + result2[0]);
        System.out.println("Boundary Indices (inclusive): " + result2[1] + " - " + result2[2]);
        System.out.println("CPU Time: " + (End2 - Start2) + " ns");
        System.out.println("---------------------------------");
        System.out.println("Total CPU Time: " + CPUTime + " ns");
    }
}
