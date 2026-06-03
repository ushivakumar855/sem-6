package travel;

public class ConfigurationManager {
    private static ConfigurationManager instance;
    private final double budgetLimit = 50000.0;
    private final String travelPolicy = "All bookings must be confirmed 24 hours in advance.";
    private final double discountRule = 0.10; // 10% discount

    private ConfigurationManager() {}

    public static synchronized ConfigurationManager getInstance() {
        if (instance == null) {
            instance = new ConfigurationManager();
        }
        return instance;
    }

    public double getBudgetLimit() { return budgetLimit; }
    public String getTravelPolicy() { return travelPolicy; }
    public double getDiscountRule() { return discountRule; }
}
