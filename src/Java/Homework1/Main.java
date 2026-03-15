package Homework1;

public class Main {
    public static void main(String[] args) {
        int[] array1 = {1, 4, 6, 10, 25, 30, 42, 43, 45, 56, 60};
        int[] array2 = {10, 20, 30, 40, 50, 60, 70};

        System.out.println("Computing intersection: ");

        for(int i = 0; i < array1.length; i++){
            for(int j = 0; j < array2.length; j++){
                if(array1[i] == array2[j]){
                    System.out.print(array1[i] + " ");
                }
            }
        }

    }
}