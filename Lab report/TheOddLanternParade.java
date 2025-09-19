package com.mycompany.theoddlanternparade;
public class TheOddLanternParade {
    public static void main(String[] args) {
         int n = 10, sum = 0;
        System.out.println("First " + n + " odd numbers:");
        for (int i = 1, count = 0; count < n; i += 2, count++) {
            System.out.print(i + " ");
            sum += i;
        }
        System.out.println("\nSum = " + sum);
     }
}
