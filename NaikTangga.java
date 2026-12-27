public class NaikTangga {
    static long panggilan = 0;
    static long[] memo = new long[100];
 
    // banyak cara naik n anak tangga, sekali langkah 1 atau 2 anak tangga
    static long cara(int n) {
        panggilan++;
        if (n <= 1) {
            return 1;
        }
        return cara(n - 1) + cara(n - 2);
    }
 
    static long caraMemo(int n) {
        panggilan++;
        if (n <= 1) {
            return 1;
        }
        if (memo[n] != 0) {
            return memo[n];                // sudah pernah dihitung
        }
        memo[n] = caraMemo(n - 1) + caraMemo(n - 2);
        return memo[n];
    }
 
    public static void main(String[] args) {
        int[] uji = {4, 10, 25, 35, 45};
        for (int n : uji) {
            panggilan = 0;
            long a = cara(n);
            long p1 = panggilan;
 
            panggilan = 0;
            memo = new long[100];
            long b = caraMemo(n);
            System.out.println("n=" + n + ": " + a + " cara | biasa "
                    + p1 + " panggilan | memo " + panggilan + " panggilan");
        }
    }
}
