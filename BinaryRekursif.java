public class BinaryRekursif {

    static int cari(String[] kata, String key, int kiri, int kanan,
                    int level) {
        if (kiri > kanan) {
            return -1;                          // base case: kosong
        }
        int tengah = kiri + (kanan - kiri) / 2;
        System.out.println("  ".repeat(level) + "cari di [" + kiri + ".."
                + kanan + "], tengah = " + kata[tengah]);
        int banding = key.compareToIgnoreCase(kata[tengah]);
        if (banding == 0) {
            return tengah;                      // base case: ketemu
        } else if (banding < 0) {
            return cari(kata, key, kiri, tengah - 1, level + 1);
        } else {
            return cari(kata, key, tengah + 1, kanan, level + 1);
        }
    }

    public static void main(String[] args) {
        String[] kamus = {"Array", "array", "bit", "byte", "class", "debug",
                          "file", "loop", "method", "object", "rekursi", "string"};
        int pos = cari(kamus, "array", 0, kamus.length - 1, 0);
        System.out.println("\"array\" ada di indeks " + pos);

        pos = cari(kamus, "rekursi", 0, kamus.length - 1, 0);
        System.out.println("\"rekursi\" ada di indeks " + pos);

        pos = cari(kamus, "java", 0, kamus.length - 1, 0);
        System.out.println("\"java\" ada di indeks " + pos);
    }
}