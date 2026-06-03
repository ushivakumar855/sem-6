class Product{
    String name;
    int price;
    float rating;

    public Product(String name, int price, float rating) {
        this.name = name;
        this.price = price;
        this.rating = rating;
    }

    void displayProductDetails(){
        System.out.printf("name : %s\n", name);
        System.out.printf("price : %d\n", price);
        System.out.printf("rating : %.1f\n", rating);
    }

}

class GroceryItems extends Product{

    public GroceryItems(String name, int price, float rating) {
        super(name,price,rating);
    }
    
    void getExpiryDate(){
        System.out.println("getExpiryDate() is called");
    }

    void displayProductDetails(){
        System.out.println("displayProductDetails() called from GroceryItems");
    }
}

class MethodOverriding{
    public static void main(String[] args) {
        // Product p = new Product("mouse",200,4.5f);
        // p.displayProductDetails();

        GroceryItems g = new GroceryItems("Milk",50,4.5f);
        // System.out.println("g.name : "+g.name);
        g.displayProductDetails();
        g.getExpiryDate();

        
    }
}