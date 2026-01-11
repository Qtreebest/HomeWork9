import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Task1");
        int [] inputArray1 = {276, 876, 768, 876, 540};
        float [] outputArray1 = new float[4];
        outputArray1[1] = Integer.MIN_VALUE;
        outputArray1[2] = Integer.MAX_VALUE;
        for (int j : inputArray1) {
            outputArray1[0] = outputArray1[0] + j;
            if (outputArray1[1] < j) {
                outputArray1[1] = j;
            }
            if (outputArray1[2] > j) {
                outputArray1[2] = j;
            }
        }
        outputArray1[3] = outputArray1[0] / inputArray1.length;
        System.out.println(Arrays.toString(inputArray1));
        System.out.println(Arrays.toString(outputArray1));


        System.out.println();
        System.out.println("Task2");
        int [] inputArray2 = {276, 876, 768, 876, 540};
        float [] outputArray2 = new float[inputArray2.length];
        float tax = 0.13f;
        int value2 = 0;
        for (int i : inputArray2) {
            outputArray2[value2] = i * tax;
            value2++;
        }
        System.out.println(Arrays.toString(outputArray2));
        System.out.println(Arrays.toString(inputArray2));


        System.out.println();
        System.out.println("task3");
        int[] inputArray3 = {2458, 8635, 3663, 7543, 7544};
        boolean[] outputArray3 = new boolean[inputArray3.length];
        int value3 = 0;
        for (int i: inputArray3) {
            if (i >= 5000){
                outputArray3[value3] = true;
            }
            value3++;
        }
        System.out.println(Arrays.toString(inputArray3));
        System.out.println(Arrays.toString(outputArray3));



        System.out.println();
        System.out.println("Task4");
        int[] inputArray4 = {8422, -96, 764224, -763, 0};
        boolean[] outputArray4 = new boolean[1];
        int value4 = 0;
        for (int i : inputArray4) {
            if (i >= 0){
                outputArray4[value4] = true;
            }else {
                outputArray4[value4] = false;
                break;
            }
        }
        System.out.println(Arrays.toString(outputArray4));
        System.out.println(Arrays.toString(inputArray4));




        System.out.println();
        System.out.println("Task5");
        int[] inputArray5 = {2345, 876, -74345, 64, -2345};
        int[] outputArray5 = new int [1];
        int value5 = 0;
        for (int i: inputArray5){
            if (i > 0){
                outputArray5[value5]++;
            }
        }
        System.out.println(Arrays.toString(inputArray5));
        System.out.println(Arrays.toString(outputArray5));
    }
}