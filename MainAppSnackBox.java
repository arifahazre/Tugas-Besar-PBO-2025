import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

/**
 * Class utama aplikasi Snack Box
 */
public class MainAppSnackBox {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TransaksiService service = new TransaksiService();
        int pilihan = -1;

        while (pilihan != 0) {

            System.out.println("\n=== SISTEM TRANSAKSI SNACK BOX ===");
            System.out.println("1. Lihat Menu Snack Box");
            System.out.println("2. Tambah Pesanan");
            System.out.println("3. Lihat Pesanan");
            System.out.println("4. Update Status Pesanan");
            System.out.println("5. Hapus Pesanan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            if (!sc.hasNextInt()) {
                System.out.println("Input harus berupa angka!");
                sc.nextLine();
                continue;
            }

            pilihan = sc.nextInt();
            sc.nextLine();

            try {
                switch (pilihan) {

                    case 1:
                         // Menampilkan menu snack box
                        System.out.println("\n--- MENU SNACK BOX ---");
                        System.out.println("1. Paket Hemat    - Rp15.000");
                        System.out.println("   (Roti + Teh Botol)");
                        System.out.println("2. Paket Reguler  - Rp25.000");
                        System.out.println("   (Roti + Snack + Air Mineral)");
                        System.out.println("3. Paket Premium  - Rp40.000");
                        System.out.println("   (Snack Lengkap + Minuman)");
                        break;

                    case 2:
                        // INPUT DATA PELANGGAN
                        System.out.print("Nama Pelanggan: ");
                        String nama = sc.nextLine();

                        System.out.print("No HP: ");
                        String hp = sc.nextLine();

                        // PILIHAN PAKET
                        System.out.println("Pilih Paket Snack Box:");
                        System.out.println("1. Paket Hemat");
                        System.out.println("2. Paket Reguler");
                        System.out.println("3. Paket Premium");
                        System.out.print("Pilihan (1-3): ");

                        int pilihPaket = sc.nextInt();
                        sc.nextLine();

                        String paket = "";
                        int harga = 0;

                        switch (pilihPaket) {
                            case 1:
                                paket = "Paket Hemat";
                                harga = 15000;
                                break;
                            case 2:
                                paket = "Paket Reguler";
                                harga = 25000;
                                break;
                            case 3:
                                paket = "Paket Premium";
                                harga = 40000;
                                break;
                            default:
                                System.out.println("Pilihan paket tidak valid!");
                                break;
                        }

                        System.out.print("Jumlah Box: ");
                        int jumlah = sc.nextInt();
                        sc.nextLine();

                        TransaksiSnack transaksi = new TransaksiSnack(
                                nama, hp, paket, jumlah, harga, LocalDateTime.now()
                        );

                        service.create(transaksi);
                        System.out.println("Pesanan berhasil ditambahkan.");
                        break;

                    case 3:
                        List<Transaksi> list = service.getAll();
                        if (list.isEmpty()) {
                            System.out.println("Belum ada data pesanan.");
                        } else {
                            for (Transaksi t : list) {
                                System.out.println(
                                        t.getId() + " | " +
                                        t.getNamaPelanggan() + " | " +
                                        t.getNamaPaket() + " | " +
                                        t.getJumlahBox() + " box | Rp" +
                                        t.getTotal() + " | " +
                                        t.getStatus()
                                );
                            }
                        }
                        break;

                    case 4:
                        System.out.print("ID Pesanan: ");
                        int idUpdate = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Pilih Status:");
                        System.out.println("1. BARU");
                        System.out.println("2. DIPROSES");
                        System.out.println("3. SELESAI");
                        System.out.print("Pilihan: ");

                        int pilihStatus = sc.nextInt();
                        sc.nextLine();

                        String status = "";

                        switch (pilihStatus) {
                            case 1:
                                status = "BARU";
                                break;
                            case 2:
                                status = "DIPROSES";
                                break;
                            case 3:
                                status = "SELESAI";
                                break;
                            default:
                                System.out.println("Status tidak valid!");
                                break;
                        }

                        service.updateStatus(idUpdate, status);
                        System.out.println("Status berhasil diperbarui.");
                        break;

                    case 5:
                        System.out.print("ID Pesanan: ");
                        int idHapus = sc.nextInt();
                        sc.nextLine();

                        service.delete(idHapus);
                        System.out.println("Pesanan berhasil dihapus.");
                        break;

                    case 0:
                        System.out.println("Terima kasih telah menggunakan aplikasi.");
                        break;

                    default:
                        System.out.println("Menu tidak tersedia.");
                }

            } catch (Exception e) {
                System.out.println("Gagal: " + e.getMessage());
            }
        }

        sc.close();
    }
}
