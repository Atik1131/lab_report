package com.mycompany.swapwithxor;
public class SwapWithXOR {
    public static void main(String[] args) {
        int a = 5, b = 10;

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After Swapping: a = " + a + ", b = " + b);
    }
}
