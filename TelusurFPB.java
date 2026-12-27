public class TelusurFPB {
 
    static String spasi(int level) {
        return "    ".repeat(level);
    }
 
    // FPB dengan algoritma Euclid
    static int fpb(int a, int b, int level) {
        System.out.println(spasi(level) + "masuk fpb(" + a + ", " + b + ")");
        int hasil;
        if (b == 0) {
            hasil = a;                     // base case
        } else {
            hasil = fpb(b, a % b, level + 1);
        }
        System.out.println(spasi(level) + "keluar fpb(" + a + ", " + b
                + ") = " + hasil);
        return hasil;
    }
 
    public static void main(String[] args) {
        int hasil = fpb(1071, 462, 0);
        System.out.println("FPB(84, 36) = " + hasil);
    }
}
