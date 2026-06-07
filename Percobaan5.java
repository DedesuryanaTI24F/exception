// Percobaan 5 - Metode exception: getMessage(), printStackTrace()
public class Percobaan5 {
    public static void main(String[] args) {
        int bil = 10;
        try {
            System.out.println(bil / 0);
        } catch (ArithmeticException e) {
            System.out.println("Pesan error: ");
            System.out.println(e.getMessage());       // pesan singkat error
            System.out.println("Info stack trace:");
            e.printStackTrace();                      // cetak ke stderr
            e.printStackTrace(System.out);            // cetak ke stdout
        } catch (Exception e) {
            System.out.println("Ini menghandle error yang terjadi");
        }
    }
}
