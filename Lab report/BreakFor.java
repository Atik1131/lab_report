package com.mycompany.breakfor;
public class BreakFor {
    public static void main(String[] args) {
        for (char ch = 'a'; ch <= 'z'; ch++) {
            if (ch == 'o') break;
            System.out.print(ch + " ");
        }
    }
}
