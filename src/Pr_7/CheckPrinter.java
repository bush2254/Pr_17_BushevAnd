package Pr_7;

import java.util.Scanner;


public class CheckPrinter {
    public static void printCheck(String[] items) {
        for( String item :items){
            String[] menu =item.split(",");
            System.out.printf("\n%-10s %-7s %-8s",menu[0],menu[1],menu[2]);

        }
    }


    public static void main(String[] args) {
        String[] data = {"Пицца, 1 шт., 310.50", "Чай, 2 шт., 113.30", "Печенье, 1 уп., 75.75"};
        printCheck(data);
    }
}
