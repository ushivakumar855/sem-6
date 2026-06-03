package travel;

public class BudgetItineraryBuilder extends ItineraryBuilder {
    @Override
    public void buildHotel() {
        itinerary.setHotel("Standard Guest House (Eligible for " + (config.getDiscountRule() * 100) + "% discount)");
    }

    @Override
    public void buildTransport() {
        itinerary.setTransport("Public Transport and Carpool");
    }

    @Override
    public void buildMealPlan() {
        itinerary.setMealPlan("Breakfast-Only Plan");
    }

    @Override
    public void buildSightseeing() {
        itinerary.setSightseeing("Walking Tours and Public Museums");
    }
}
