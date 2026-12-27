public class MenaraHanoi {
    static int langkah = 0;
 
    static void hanoi(int n, char asal, char bantu, char tujuan) {
        if (n == 0) {
            return;
        }
        hanoi(n - 1, asal, tujuan, bantu);   // pindahkan n-1 ke bantu
        langkah++;
        System.out.println(langkah + ". Piringan " + n + ": "
                + asal + " -> " + tujuan);
        hanoi(n - 1, bantu, asal, tujuan);   // n-1 dari bantu ke tujuan
    }
 
    public static void main(String[] args) {
        hanoi(3, 'A', 'B', 'C');
        System.out.println("Total langkah: " + langkah);
    }
}

