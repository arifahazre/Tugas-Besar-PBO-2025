import java.time.LocalDateTime;

/**
 * Subclass Transaksi khusus snack box
 */
public class TransaksiSnack extends Transaksi {

    public TransaksiSnack(String namaPelanggan, String noHp, String namaPaket,
                          int jumlahBox, int hargaSatuan, LocalDateTime tanggalAmbil) {
        super(namaPelanggan, noHp, namaPaket, jumlahBox, hargaSatuan, tanggalAmbil);
    }

    // Override method hitung total
    @Override
    public int hitungTotal() {
        return jumlahBox * hargaSatuan;
    }
}