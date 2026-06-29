package inventory;

import java.util.HashMap;
import java.util.Map;

public class ExportStrategyFactory {
    private static final Map<String, ExportStrategy> strategies = new HashMap<>();

    static {
        strategies.put("ELECTRONICS", new ElectronicsExportStrategy());
        strategies.put("PERISHABLE_FOOD", new PerishableFoodExportStrategy());
        strategies.put("HEAVY_MACHINERY", new HeavyMachineryExportStrategy());
        strategies.put("HAZARDOUS_CHEMICALS", new HazardousChemicalsExportStrategy());
    }

    public static void registerStrategy(String productCategory, ExportStrategy strategy) {
        strategies.put(productCategory, strategy);
    }

    public static ExportStrategy getStrategy(String productCategory) {
        ExportStrategy strategy = strategies.get(productCategory);
        if (strategy == null) {
            throw new RuntimeException("Product category not supported for export");
        }
        return strategy;
    }
}
