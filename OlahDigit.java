public class OlahDigit {
 
    static int jumlahDigit(int n) {
        if (n < 10) {
            return n;                      // tinggal 1 digit
        }
        return (n % 10) + jumlahDigit(n / 10);
    }
 
    static int banyakDigit(int n) {
        if (n < 10) {
            return 1;
        }
        return 1 + banyakDigit(n / 10);
    }

    static int balikAngka(int n, int hasil) {
         if (n == 0) {
            return hasil;
        }
        return balikAngka(n / 10, hasil * 10 + (n % 10));
}
   
 
    public static void main(String[] args) {
        int angka = 1234;
        System.out.println("Bilangan      : " + angka);
        System.out.println("Jumlah digit  : " + jumlahDigit(angka));
        System.out.println("Banyak digit  : " + banyakDigit(angka));
        System.out.println("jumlahDigit(987) = " + jumlahDigit(987));
        System.out.println("BalikAngka : " + balikAngka(angka, angka));
    }
    
}
