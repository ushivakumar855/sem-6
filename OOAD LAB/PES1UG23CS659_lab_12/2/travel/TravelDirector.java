package travel;

public class TravelDirector {
    private ItineraryBuilder builder;

    public void setBuilder(ItineraryBuilder builder) {
        this.builder = builder;
    }

    public Itinerary constructItinerary() {
        builder.createNewItinerary();
        builder.buildHotel();
        builder.buildTransport();
        builder.buildMealPlan();
        builder.buildSightseeing();
        return builder.getItinerary();
    }
}
