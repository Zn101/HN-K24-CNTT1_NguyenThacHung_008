package inventory;

public class ElectronicsExportStrategy implements ExportStrategy {
    @Override
    public void execute(Product product, int quantity) {
        System.out.println("Applying anti-static packaging...");
        System.out.println("Scanning IMEI/Serial numbers...");
    }
}
