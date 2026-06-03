package travel;

public abstract class ItineraryBuilder {
    protected Itinerary itinerary;
    protected ConfigurationManager config = ConfigurationManager.getInstance();

    public void createNewItinerary() {
        itinerary = new Itinerary();
    }

    public Itinerary getItinerary() {
        return itinerary;
    }

    public abstract void buildHotel();
    public abstract void buildTransport();
    public abstract void buildMealPlan();
    public abstract void buildSightseeing();
}
