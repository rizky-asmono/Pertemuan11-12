public class BatasStack {
    static int kedalaman = 0;
 
  
 static void selam(int a, int b, int c) {
    kedalaman++;
    selam(a, b, c);
}
    public static void main(String[] args) {
        try {
            selam(1, 2, 3);
        } catch (StackOverflowError e) {
            System.out.println("StackOverflowError setelah "
                    + kedalaman + " panggilan");
        }
    }
}
