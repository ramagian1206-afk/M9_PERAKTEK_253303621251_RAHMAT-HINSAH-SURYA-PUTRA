import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class GuildSystem {

    public static void main(String[] args) {

        // ==============================
        // IMPLEMENTASI SET
        // ==============================

        // Set digunakan agar data tidak bisa double
        HashSet<String> registeredID = new HashSet<>();

        // Menambahkan ID guild
        registeredID.add("A01");
        registeredID.add("A02");
        registeredID.add("A01"); // Tidak akan masuk karena sudah ada

        // Print jumlah data
        System.out.println("Jumlah Registered ID : " + registeredID.size());

        // Menampilkan isi Set
        System.out.println("Isi Registered ID:");
        for (String id : registeredID) {
            System.out.println(id);
        }

        // ==============================
        // IMPLEMENTASI LIST
        // ==============================

        // List digunakan karena log boleh duplikat
        ArrayList<String> loginHistory = new ArrayList<>();

        // Menambahkan log aktivitas
        loginHistory.add("A01 logged in");
        loginHistory.add("A02 logged in");
        loginHistory.add("A01 logged in");

        // Menampilkan isi log
        System.out.println("\nLogin History:");
        for (String log : loginHistory) {
            System.out.println(log);
        }

        // ==============================
        // IMPLEMENTASI MAP
        // ==============================

        // Map digunakan untuk pencarian cepat berdasarkan ID
        HashMap<String, String> memberJob = new HashMap<>();

        // Memasukkan data ke HashMap
        memberJob.put("A01", "Sniper");
        memberJob.put("A02", "Healer");

        // Mengambil data secara instan menggunakan key
        String job = memberJob.get("A02");

        // Menampilkan hasil pencarian
        System.out.println("\nJob dari ID A02 : " + job);
    }
}