package ui;

import model.Contact;
import service.ContactService;

import java.sql.SQLException;
import java.util.Scanner;

public class Menu {
    private ContactService service = new ContactService();
    private Scanner sc = new Scanner(System.in);

    public void tampilMenu() throws SQLException {
        while (true) {
            System.out.println("\n1. Tambah Kontak");
            System.out.println("2. Lihat Semua Kontak");
            System.out.println("3. Hapus Kontak");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            int pilih = sc.nextInt(); sc.nextLine();

            if (pilih == 0) break;

            switch (pilih) {
                case 1:
                    System.out.print("Nama: ");
                    String nama = sc.nextLine();
                    System.out.print("Nomor: ");
                    String nomor = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Alamat: ");
                    String alamat = sc.nextLine();
                    service.tambahKontak(nama, nomor, email, alamat);
                    break;

                case 2:
                    for (Contact c : service.tampilSemua()) {
                        System.out.println(c.getId() + " | " + c.getNama() + " | " + c.getNomor());
                    }
                    break;
                case 3:
                    System.out.print("ID yang dihapus: ");
                    try {
                        int id = sc.nextInt(); // Ubah 'scanner' jadi 'sc'
                        sc.nextLine();         // Ubah 'scanner' jadi 'sc'

                        // Gunakan nama variabel 'service' agar sesuai dengan baris 38
                        service.hapusKontak(id);
                        System.out.println("✅ Kontak dengan ID " + id + " berhasil dihapus.");

                    } catch (java.util.InputMismatchException e) {
                        System.out.println("❌ Error: ID harus berupa ANGKA, bukan huruf!");
                        sc.nextLine();         // Ubah 'scanner' jadi 'sc' (PENTING!)
                    }
                    break;
            }
        }
    }
}
