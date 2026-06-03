package travel;

public class Main {
    public static void main(String[] args) {
        TravelDirector director = new TravelDirector();
        ConfigurationManager config = ConfigurationManager.getInstance();

        System.out.println("Global Travel Policy: " + config.getTravelPolicy());
        System.out.println("==========================================");

        // Construct Luxury Itinerary
        System.out.println("Constructing Luxury Itinerary...");
        director.setBuilder(new LuxuryItineraryBuilder());
        Itinerary luxury = director.constructItinerary();
        System.out.println(luxury);
        System.out.println("==========================================");

        // Construct Budget Itinerary
        System.out.println("Constructing Budget Itinerary...");
        director.setBuilder(new BudgetItineraryBuilder());
        Itinerary budget = director.constructItinerary();
        System.out.println(budget);
    }
}
