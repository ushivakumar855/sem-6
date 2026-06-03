package travel;

public class LuxuryItineraryBuilder extends ItineraryBuilder {
    @Override
    public void buildHotel() {
        itinerary.setHotel("5-Star Premium Villa (Max Budget: " + config.getBudgetLimit() + ")");
    }

    @Override
    public void buildTransport() {
        itinerary.setTransport("Private Limousine");
    }

    @Override
    public void buildMealPlan() {
        itinerary.setMealPlan("Full Board Gourmet Dining");
    }

    @Override
    public void buildSightseeing() {
        itinerary.setSightseeing("Private Yacht Tour and Helicopter Ride");
    }
}
