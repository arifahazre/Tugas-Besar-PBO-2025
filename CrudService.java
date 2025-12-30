import java.util.List;

/**
 * Interface CRUD sebagai kontrak method
 */
public interface CrudService<T> {

    void create(T data) throws Exception;

    List<T> getAll() throws Exception;

    void updateStatus(int id, String status) throws Exception;

    void delete(int id) throws Exception;
}