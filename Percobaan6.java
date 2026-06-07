// Percobaan 6 - Keyword throw untuk melempar exception secara manual
public class Percobaan6 {
    static void demo() {
        NullPointerException t;
        t = new NullPointerException("Coba Throw");
        throw t;
        // Baris setelah throw tidak pernah dieksekusi (unreachable code)
        // System.out.println("Ini tidak lagi dicetak");
    }

    public static void main(String[] args) {
        try {
            demo();
            System.out.println("Selesai"); // tidak dieksekusi karena exception
        } catch (NullPointerException e) {
            System.out.println("Ada pesan error: " + e);
        }
    }
}
