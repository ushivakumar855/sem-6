package travel;

public class Itinerary {
    private String hotel;
    private String transport;
    private String mealPlan;
    private String sightseeing;

    public void setHotel(String hotel) { this.hotel = hotel; }
    public void setTransport(String transport) { this.transport = transport; }
    public void setMealPlan(String mealPlan) { this.mealPlan = mealPlan; }
    public void setSightseeing(String sightseeing) { this.sightseeing = sightseeing; }

    @Override
    public String toString() {
        return "Itinerary Details:\n" +
               "- Hotel: " + hotel + "\n" +
               "- Transport: " + transport + "\n" +
               "- Meal Plan: " + mealPlan + "\n" +
               "- Sightseeing: " + sightseeing;
    }
}
