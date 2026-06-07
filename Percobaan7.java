// Percobaan 7 - throw new Exception() langsung & metode toString()
public class Percobaan7 {
    public static void main(String[] args) {
        try {
            throw new Exception("Here's my Exception");
        } catch (Exception e) {
            System.out.println("Caught Exception");
            System.out.println("e.getMessage(): " + e.getMessage());   // pesan saja
            System.out.println("e.toString(): " + e.toString());       // kelas + pesan
            System.out.println("e.printStackTrace():");
            e.printStackTrace();                                        // stack lengkap
        }
    }
}
