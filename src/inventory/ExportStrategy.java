package inventory;

public interface ExportStrategy {
    void execute(Product product, int quantity);
}
