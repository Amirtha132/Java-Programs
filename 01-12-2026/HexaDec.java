/*Write a java program to get 2 hexadecimal inputs from user and performs subtraction
and print the result in decimal number */

import java.util.Scanner;
class HexaDec{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first hexa num:");
        String a = sc.next();
        System.out.println("Enter second hexa num:");
        String b = sc.next();

        int x = Integer.parseInt(a, 16);
        int y = Integer.parseInt(b, 16);

        int result = x - y;

        System.out.println("Decimal Result="+result);
    }
}