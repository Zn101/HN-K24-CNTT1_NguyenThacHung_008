package inventory;

public class TestInventoryExport {
    public static void main(String[] args) {
        InventoryExportService exportService = new InventoryExportService();

        // 1. Test ELECTRONICS
        System.out.println("--- Test ELECTRONICS ---");
        Product phone = new Product("P001", "Smartphone", 100);
        ExportTicket ticket1 = exportService.processExport(phone, 2, "ELECTRONICS");
        System.out.println("Remaining stock: " + phone.getStockQuantity());
        System.out.println("Ticket status: " + ticket1.getStatus());

        // 2. Test PERISHABLE_FOOD
        System.out.println("\n--- Test PERISHABLE_FOOD ---");
        Product milk = new Product("P002", "Fresh Milk", 50);
        ExportTicket ticket2 = exportService.processExport(milk, 5, "PERISHABLE_FOOD");
        System.out.println("Remaining stock: " + milk.getStockQuantity());
        System.out.println("Ticket status: " + ticket2.getStatus());

        // 3. Test HEAVY_MACHINERY
        System.out.println("\n--- Test HEAVY_MACHINERY ---");
        Product crane = new Product("P003", "Tower Crane", 5);
        ExportTicket ticket3 = exportService.processExport(crane, 1, "HEAVY_MACHINERY");
        System.out.println("Remaining stock: " + crane.getStockQuantity());
        System.out.println("Ticket status: " + ticket3.getStatus());

        // 4. Test HAZARDOUS_CHEMICALS
        System.out.println("\n--- Test HAZARDOUS_CHEMICALS ---");
        Product acid = new Product("P004", "Hydrochloric Acid", 20);
        ExportTicket ticket4 = exportService.processExport(acid, 3, "HAZARDOUS_CHEMICALS");
        System.out.println("Remaining stock: " + acid.getStockQuantity());
        System.out.println("Ticket status: " + ticket4.getStatus());

        // 5. Test Insufficient Stock Error
        System.out.println("\n--- Test Insufficient Stock Error ---");
        try {
            exportService.processExport(phone, 200, "ELECTRONICS");
        } catch (RuntimeException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

        // 6. Test Unsupported Category Error
        System.out.println("\n--- Test Unsupported Category Error ---");
        try {
            exportService.processExport(phone, 1, "TOYS");
        } catch (RuntimeException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }
        
        System.out.println("\nAll tests completed successfully!");
    }
}
