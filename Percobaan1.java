// Percobaan 1 - ArrayIndexOutOfBoundsException dengan try-catch umum
public class Percobaan1 {
    public static void main(String[] args) {
        int a[] = new int[5]; // array berukuran 5, indeks valid: 0-4
        try {
            a[5] = 100; // indeks 5 melebihi batas, memicu exception
        } catch (Exception e) {
            System.out.println("Terjadi pelanggaran memory");
        }
    }
}
