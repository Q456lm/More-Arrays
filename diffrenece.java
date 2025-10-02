/*
Name:Clarence Bunting
Date:10/2/2025
Description: Finds the differnce between the maximum and minimum values in an array.
*/

import java.util.Scanner;

public class diffrenece {

    public static int int_input(String msg){ //Gets Integer User Input
        Scanner scanner = new Scanner(System.in);
        
        System.out.print(msg);
        int ret = scanner.nextInt();
        //scanner.close();
        return ret;
        
    }

    public static int maxDifference(int[] arry){
        int min = arry[0];
        int max = arry[0];

        for (int item : arry){
            if (item < min){
                min = item;
            }
            else if (item>max){
                max = item;
            }
        }

        return max-min;
    }
    public static void main(String[] args) {
        int length = int_input("How many numbers: ");
        
        int[] items = new int[length];
        for (int i = 0; i < items.length; i++){
            items[i] = int_input("Enter a number: ");
        }
        System.out.println("Maximum Difference: "+ maxDifference(items));
        
    }
}
