package inventory;

public class ExportTicket {
    private String productId;
    private int quantity;
    private String status;

    public ExportTicket(String productId, int quantity, String status) {
        this.productId = productId;
        this.quantity = quantity;
        this.status = status;
    }

    public String getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getStatus() {
        return status;
    }
}
