/*Q5-Type promotion Lab */
class Promotion{
    static void show(Object x) {
        System.out.println(x + " : " + x.getClass().getSimpleName());
    }

    public static void main(String[] args) {

        byte a = 10, b = 20;
        show(a + b);

        char ch = 'A';
        int n = 10;
        show(ch + n);

        int x = 5;
        x *= 2.5;
        show(x);

        show(5 / 2);
        show(5.0 / 2);

        int num = 16777217;
        float f = num;
        show(f);
    }
}
