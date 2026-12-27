public class HitungMundur {
 
    static void mundur(int n) {
        if (n == 0) {
            System.out.println("Meluncur!");
            return;                        // base case
        }
        System.out.println(n + "...");
        mundur(n - 1);
    }
 
    static void naik(int n) {
        if (n == 0) {
            return;
        }
        naik(n - 1);
        if(n % 2 == 0) {                      // panggil dulu
        System.out.print(n + " ");}         // baru cetak
    }
 
    public static void main(String[] args) {
        mundur(5);
        System.out.print("Naik: ");
        naik(5);
        System.out.println();
    }
}
