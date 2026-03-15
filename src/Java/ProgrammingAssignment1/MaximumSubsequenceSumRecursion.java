package ProgrammingAssignment1;
import java.util.Random;

public class Algorithm3 {
    public static int[] maxSumRec(int[] a, int left, int right){
        if(left == right) return new int[] {a[left], left, right}; //base case

        int center = (left + right) / 2;
        int[] maxLeftSum = maxSumRec(a, left, center);
        int[] maxRightSum = maxSumRec(a, center + 1, right);

        int maxLeftBorderSum = Integer.MIN_VALUE;
        int leftBorderSum = 0;
        int leftIndex = -1;
        for (int i = center; i >= left; i--) {
            leftBorderSum += a[i];
            if (leftBorderSum > maxLeftBorderSum) {
                maxLeftBorderSum = leftBorderSum;
                leftIndex = i;
            }
        }

        int maxRightBorderSum = Integer.MIN_VALUE;
        int rightBorderSum = 0;
        int rightIndex = -1;
        for (int j = center + 1; j <= right; j++) {
            rightBorderSum += a[j];
            if (rightBorderSum > maxRightBorderSum) {
                maxRightBorderSum = rightBorderSum;
                rightIndex = j;
            }
        }

        int[] crossSum = {maxLeftBorderSum + maxRightBorderSum, leftIndex, rightIndex};
        if(maxLeftSum[0] >= maxRightSum[0] && maxLeftSum[0] >= crossSum[0]){
            return maxLeftSum;
        } else if(maxRightSum[0] >= maxLeftSum[0] && maxRightSum[0] >= crossSum[0]){
            return maxRightSum;
        } else{
            return crossSum;
        }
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
        int[] result = maxSumRec(a, 0, a.length - 1);
        long End1 = System.nanoTime();

        long Start2 = System.nanoTime();
        int[] result2 = maxSumRec(b, 0, b.length - 1);
        long End2 = System.nanoTime();

        //Total CPU time
        long CPUTime = (End2 - Start2) + (End1 - Start1);

        System.out.println("Algorithm #3");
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
