/*
Name: Clarence Bunting
Date: 10/2/2025
Description:  Gets even and odd numbers in a list.
*/

import java.util.Scanner;

public class even{
    public static int int_input(String msg){ //Gets Integer User Input
        Scanner scanner = new Scanner(System.in);
        
        System.out.print(msg);
        int ret = scanner.nextInt();
        return ret;
    }

    public static int[] getEvens(int[] arry){
        int evens = 0;
        for (int item : arry){
            if (item%2==0){
                evens ++;
            }
        }
        int[] even_list = new int[evens];

        int index = 0;
        for (int item : arry){
            if (item%2==0){
                even_list[index] = item;
                index++;
            }
        }

        return even_list;
    }

    public static int[] getOdds(int[] arry){
        int odds = 0;
        for (int item : arry){
            if (item%2==1){
                odds ++;
            }
        }
        int[] odd_list = new int[odds];

        int index = 0;
        for (int item : arry){
            if (item%2==1){
                System.out.println(index);
                odd_list[index] = item;
                index++;
            }
        }

        return odd_list;
    }


    public static void main(String[] args) {
        int[] int_list = new int[15];

        for (int index = 0; index < int_list.length; index++){
            int_list[index] = int_input("Enter a number: ");
        }
        int[] odd_list = getOdds(int_list);
        int[] even_list = getEvens(int_list);

        System.out.print("Even Numbers: ");
        for (int even : even_list){
            System.out.print(even+" ");
        }
        System.out.println();

        System.out.print("Odd Numbers: ");
        for (int odd : odd_list){
            System.out.print(odd+" ");
        }
    }
}