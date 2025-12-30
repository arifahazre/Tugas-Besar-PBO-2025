import java.util.List;

/**
 * Class service untuk logika bisnis transaksi
 */
public class TransaksiService implements CrudService<Transaksi> {

    private final TransaksiRepository repo = new TransaksiRepository();

    @Override
    public void create(Transaksi data) throws Exception {
        // Validasi jumlah box
        if (data.getJumlahBox() <= 0) {
            throw new IllegalArgumentException("Jumlah box harus lebih dari 0");
        }
        repo.insert(data);
    }

    @Override
    public List<Transaksi> getAll() throws Exception {
        return repo.selectAll();
    }

    @Override
    public void updateStatus(int id, String status) throws Exception {
        repo.updateStatus(id, status);
    }

    @Override
    public void delete(int id) throws Exception {
        repo.delete(id);
    }
}