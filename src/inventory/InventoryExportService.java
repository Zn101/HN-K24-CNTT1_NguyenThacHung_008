package inventory;

public class InventoryExportService {
    public ExportTicket processExport(Product product, int quantity, String productCategory) {
        if (product.getStockQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock in warehouse");
        }

        System.out.println("Initiating export process for: " + product.getName());

        // Delegate product-specific packaging/shipping logic to the strategy
        ExportStrategy strategy = ExportStrategyFactory.getStrategy(productCategory);
        strategy.execute(product, quantity);

        product.setStockQuantity(product.getStockQuantity() - quantity);
        return new ExportTicket(product.getId(), quantity, "READY_FOR_DISPATCH");
    }
}