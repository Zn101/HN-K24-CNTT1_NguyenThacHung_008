package inventory;

public class HazardousChemicalsExportStrategy implements ExportStrategy {
    @Override
    public void execute(Product product, int quantity) {
        System.out.println("Checking chemical certification...");
        System.out.println("Applying leak-proof packaging...");
        System.out.println("Applying hazard warning labels...");
        System.out.println("Booking specialized transport vehicle...");
    }
}
