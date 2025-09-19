
package com.mycompany.breakdowhile;

public class BreakDoWhile {

    public static void main(String[] args) {
        char ch = 'a';
        do {
            if (ch == 'k') break;
            System.out.print(ch + " ");
            ch++;
        } while (ch <= 'z');
    }
}
