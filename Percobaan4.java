// Percobaan 4 - Multiple exception dalam satu blok try
public class Percobaan4 {
    public static void main(String[] args) {
        int bil = 10;
        String b[] = {"a", "b", "c"};
        try {
            System.out.println(bil / 0);   // ArithmeticException terjadi duluan
            System.out.println(b[3]);      // baris ini tidak pernah dieksekusi
        } catch (ArithmeticException e) {
            System.out.println("Terjadi Aritmatika error");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Melebihi jumlah array");
        } catch (Exception e) {
            System.out.println("Ini menghandle error yang terjadi");
        }
    }
}
