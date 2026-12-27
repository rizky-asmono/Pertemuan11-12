public class CariNIM {
    static int perbandingan = 0;

    static int cariNIM(String[] daftar, String key) {
        perbandingan = 0;
        for (int i = 0; i < daftar.length; i++) {
            perbandingan++;
            if (daftar[i].equals(key)) {
                return i;
            }
        }
        return -1;
    }

    static int cariNama(String[] daftarNama, String key) {
        perbandingan = 0;
        for (int i = 0; i < daftarNama.length; i++) {
            perbandingan++;
            if (daftarNama[i].equalsIgnoreCase(key)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        String[] nim = {"2341720017", "2341720102", "2341720056",
                        "2341720233", "2341720089", "2341720145"};
        String[] nama = {"Arya", "Bunga", "Cahyo", "Dewi", "Eka", "Fajar"};

        String[] ujiNIM = {"2341720017", "2341720089", "2341720999"};
        System.out.println("=== Pencarian NIM ===");
        for (String key : ujiNIM) {
            int pos = cariNIM(nim, key);
            if (pos != -1) {
                System.out.print(key + " -> " + nama[pos] + " (indeks " + pos + ")");
            } else {
                System.out.print(key + " -> tidak terdaftar");
            }
            System.out.println(", " + perbandingan + " perbandingan");
        }

        String[] ujiNama = {"dewi", "ARYA", "Zaki"};
        System.out.println("\n=== Pencarian Nama (Case-Insensitive) ===");
        for (String key : ujiNama) {
            int pos = cariNama(nama, key);
            if (pos != -1) {
                System.out.print(key + " -> " + nim[pos] + " (" + nama[pos] + ", indeks " + pos + ")");
            } else {
                System.out.print(key + " -> tidak terdaftar");
            }
            System.out.println(", " + perbandingan + " perbandingan");
        }

        // jebakan operator ==
        String ketik = new String("2341720017");
        System.out.println("\n== : " + (nim[0] == ketik));
        System.out.println("equals : " + nim[0].equals(ketik));
    }
}