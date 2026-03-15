package ProgrammingAssignment1;
import java.util.Random;

public class Algorithm4 {
    public static int[] dynamicMaxSum(int[] a){
        int[] MS = new int[a.length];
        int maxSum = Integer.MIN_VALUE;
        int rightBound = -1;
        int leftBound = -1;

        //compute the max sum from each array element
        MS[0] = a[0];
        for (int i = 1; i < a.length; i++) {
            MS[i] = Math.max(MS[i-1] + a[i], a[i]); //if max sum is less than the value of a[i], take the value
        }

        //go through MS array to find max sum
        for(int i = 0; i < MS.length; i++){
            if(MS[i] > maxSum){
                maxSum = MS[i];
                rightBound = i; //compute right bound index
            }
        }

        //find left bound index by subtracting each a[i] from maxSum until 0, starting at right bound index
        int tempSum = maxSum;
        for(int i = rightBound; i >= 0; i--){ //worst complexity of O(n)
            tempSum -= a[i];
            if(tempSum == 0){
                leftBound = i;
            }
        }

        return new int[]{maxSum, leftBound, rightBound};
    }

    public static void main(String[] args){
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
        int[] result = dynamicMaxSum(a);
        long End1 = System.nanoTime();

        long Start2 = System.nanoTime();
        int[] result2 = dynamicMaxSum(b);
        long End2 = System.nanoTime();

        //Total CPU time
        long CPUTime = (End2 - Start2) + (End1 - Start1);

        System.out.println("Algorithm #4");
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
