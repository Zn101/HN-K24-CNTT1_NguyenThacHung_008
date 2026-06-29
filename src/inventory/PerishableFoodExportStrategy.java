package inventory;

public class PerishableFoodExportStrategy implements ExportStrategy {
    @Override
    public void execute(Product product, int quantity) {
        System.out.println("Checking expiration dates...");
        System.out.println("Packing with dry ice and thermal insulation...");
        System.out.println("Booking fast-track cold chain transport...");
    }
}
