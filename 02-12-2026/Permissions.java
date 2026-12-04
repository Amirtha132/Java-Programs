/*Q1-Smart Locker Permissions */
class Permissions {
    static int grant(int a, int b) {
        return a | b;
    }

    static int revoke(int a, int b) {
        return a & ~b;
    }

    static boolean has(int a, int b) {
        return (a & b) != 0;
    }

    static int toggle(int a, int b) {
        return a ^ b;
    }

    static String describe(int a) {
        String s = "";
        if (has(a, 1)) s += "ENTER|";
        if (has(a, 2)) s += "LOCK|";
        if (has(a, 4)) s += "GUEST|";
        if (has(a, 8)) s += "FREEZE|";

        if (s.equals("")) return "NONE";
        return s.substring(0, s.length() - 1);
    }

    public static void main(String[] args) {
        int a = 0;

        a = grant(a, 1);
        a = grant(a, 4);
        System.out.println(describe(a));

        a = toggle(a, 2);
        System.out.println(describe(a));

        a = revoke(a, 1);
        System.out.println(describe(a));
    }
}
