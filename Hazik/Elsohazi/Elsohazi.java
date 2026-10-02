public class Metodusok {

    public static void main(String[] args) {
        System.out.println("--- 1. Feladat ---");
        feladat1(5, 2, 8);

        System.out.println("\n--- 2. Feladat ---");
        feladat2(3.5, -9.1, 4.2);

        System.out.println("\n--- 3. Feladat ---");
        System.out.println("haromszog: " + feladat3(3.0, 4.0, 5.0));

        System.out.println("\n--- 4. Feladat ---");
        System.out.println("szoko: " + feladat4(2000, 2024));

        System.out.println("\n--- 5. Feladat ---");
        System.out.println("hanyados: " + feladat5(17, 3));

        System.out.println("\n--- 6. Feladat ---");
        System.out.println("prim: " + feladat6(29));

        System.out.println("\n--- 7. Feladat ---");
        feladat7(10);

        System.out.println("\n--- 8. Feladat ---");
        feladat8(123456);

        System.out.println("\n--- 9. Feladat ---");
        System.out.println("fakt: " + feladat9(5));

        System.out.println("\n--- 10. Feladat ---");
        feladat10(10, 30, 4);

        System.out.println("\n--- 11. Feladat ---");
        System.out.println("fib: " + feladat11(50));

        System.out.println("\n--- 12. Feladat ---");
        feladat12();
    }

    public static void feladat1(int a, int b, int c) {
        if (a > b) { int temp = a; a = b; b = temp; }
        if (a > c) { int temp = a; a = c; c = temp; }
        if (b > c) { int temp = b; b = c; c = temp; }
        System.out.println(a + ", " + b + ", " + c);
    }

    public static void feladat2(double a, double b, double c) {
        double min = a;
        if (b < min) min = b;
        if (c < min) min = c;

        double absA = Math.abs(a);
        double absB = Math.abs(b);
        double absC = Math.abs(c);
        
        double maxAbs = absA;
        if (absB > maxAbs) maxAbs = absB;
        if (absC > maxAbs) maxAbs = absC;

        System.out.println("min: " + min);
        System.out.println("max abs: " + maxAbs);
    }

    public static boolean feladat3(double a, double b, double c) {
        if (a + b > c && a + c > b && b + c > a) {
            return true;
        } else {
            return false;
        }
    }

    public static int feladat4(int ev1, int ev2) {
        int db = 0;
        int kezdo = Math.min(ev1, ev2);
        int veg = Math.max(ev1, ev2);
        for (int i = kezdo; i <= veg; i++) {
            if ((i % 4 == 0 && i % 100 != 0) || (i % 400 == 0)) {
                db++;
            }
        }
        return db;
    }

    public static int feladat5(int a, int b) {
        int hanyados = 0;
        while (a >= b) {
            hanyados = hanyados + 1;
            a = a - b;
        }
        return hanyados;
    }

    public static boolean feladat6(int n) {
        if (n < 2) return false;
        boolean valasz = true;
        for (int oszto = 2; oszto <= Math.sqrt(n); oszto++) {
            if (n % oszto == 0) {
                valasz = false;
            }
        }
        return valasz;
    }

    public static void feladat7(int n) {
        int a = 1;
        int b = 0;
        for (int k = 1; k <= n; k++) {
            System.out.print(b + " ");
            b = a + b;
            a = b - a;
        }
        System.out.println();
    }

    public static void feladat8(int n) {
        int ujszam = 0;
        while (n != 0) {
            ujszam = (ujszam * 10) + (n % 10);
            n = n / 10;
        }
        System.out.println(ujszam);
    }

    public static long feladat9(int szam) {
        long fakt = 1;
        for (int i = 1; i <= szam; i++) {
            fakt = fakt * i;
        }
        return fakt;
    }

    public static void feladat10(int n1, int n2, int k) {
        int kezdo = Math.min(n1, n2);
        int veg = Math.max(n1, n2);
        for (int i = kezdo; i <= veg; i++) {
            if (i % k == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    public static int feladat11(int n) {
        int a = 0;
        int b = 1;
        int c = a + b;
        while (c <= n) {
            a = b;
            b = c;
            c = a + b;
        }
        return c;
    }

    public static void feladat12() {
        for (int i = 1; i < 1000; i++) {
            int szam = i;
            int osszeg = 0;
            while (szam != 0) {
                int szamjegy = szam % 10;
                osszeg = osszeg + (szamjegy * szamjegy * szamjegy);
                szam = szam / 10;
            }
            if (osszeg == i) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}
