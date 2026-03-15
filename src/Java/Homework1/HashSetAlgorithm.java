package Homework1;

import java.util.*;

public class HashSetAlgorithm {
    public static void main(String[] args) {
        int[] array1 = {5, 2, 3, 10, 11, 17, 20, 31};
        int[] array2 = {2, 9, 4, 15, 20, 3, 10, 28};

        System.out.println("Computing intersection: ");
        HashSet<Integer> mySet = new HashSet<Integer>();

        for(int num : array1) {mySet.add(num);}

        for(int i = 0; i < array2.length; i++) {
            if(mySet.contains(array2[i])) {
                System.out.print(array2[i] + " ");
            }
        }

    }
}
