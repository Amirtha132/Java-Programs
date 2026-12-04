/*Q4-Number Swap and Bit Tricks */

class Main {
    public static void main(String[] args) {
        int a = 10, b = 20;

        
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("Swap: " + a + " " + b);

        int n = 8;

        System.out.println("Power of 2: " +
            (n > 0 && (n & (n - 1)) == 0));

        
        int x = 7, count = 0;
        while (x > 0) {
            count += x & 1;
            x = x >> 1;
        }
        System.out.println("Set bits: " + count);

        System.out.println("Odd: " + ((n & 1) != 0));

        System.out.println("Multiply by 8: " + (n << 3));
        System.out.println("Divide by 4: " + (n >> 2));

        int y = -8;
        System.out.println("Right shift: " + (y >> 2));
        System.out.println("Unsigned shift: " + (y >>> 2));
    }
}
