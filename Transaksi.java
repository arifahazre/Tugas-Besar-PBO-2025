import java.time.LocalDateTime;

/**
 * Superclass yang merepresentasikan transaksi snack box
 */
public class Transaksi {

    protected int id;
    protected String namaPelanggan;
    protected String noHp;
    protected String namaPaket;
    protected int jumlahBox;
    protected int hargaSatuan;
    protected int total;
    protected LocalDateTime tanggalAmbil;
    protected String status;

    // Constructor kosong
    public Transaksi() {}

    // Constructor dengan parameter
    public Transaksi(String namaPelanggan, String noHp, String namaPaket,
                     int jumlahBox, int hargaSatuan, LocalDateTime tanggalAmbil) {
        this.namaPelanggan = namaPelanggan;
        this.noHp = noHp;
        this.namaPaket = namaPaket;
        this.jumlahBox = jumlahBox;
        this.hargaSatuan = hargaSatuan;
        this.total = hitungTotal(); // hitung total otomatis
        this.tanggalAmbil = tanggalAmbil;
        this.status = "BARU";
    }

    // Method menghitung total harga
    public int hitungTotal() {
        return jumlahBox * hargaSatuan;
    }

    // Getter dan Setter
    public int getId() { return id; }
    public String getNamaPelanggan() { return namaPelanggan; }
    public String getNoHp() { return noHp; }
    public String getNamaPaket() { return namaPaket; }
    public int getJumlahBox() { return jumlahBox; }
    public int getHargaSatuan() { return hargaSatuan; }
    public int getTotal() { return total; }
    public LocalDateTime getTanggalAmbil() { return tanggalAmbil; }
    public String getStatus() { return status; }

    public void setId(int id) { this.id = id; }
    public void setStatus(String status) { this.status = status; }
}