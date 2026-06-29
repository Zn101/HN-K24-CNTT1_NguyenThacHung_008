package inventory;

public class HeavyMachineryExportStrategy implements ExportStrategy {
    @Override
    public void execute(Product product, int quantity) {
        System.out.println("Booking forklift and heavy cargo truck...");
        System.out.println("Purchasing additional transit insurance...");
    }
}
