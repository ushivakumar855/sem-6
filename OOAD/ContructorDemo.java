class Rect{
    int len, width;

    // You cannot call the constructor explicitly.
    //So what are the attributes are passing through the constructor, They has to be declared inside the class first

    // 1
    // private Rect()

    // Rect(int len, int width){
    //     System.out.println("constructor is called");
    //     this.len = len;
    //     this.width = width;
    // }


    //2
    Rect(){

    }
    Rect(Rect r){
        this.len = r.len;
        this.width = r.width;

    }


    void dsplay(){
        System.out.println("display method is called");
        System.out.println("area of Rect : "+ (len*width));
    }

}

class ContructorDemo{
    public static void main(String[] args) {

        // Rect r1 = new Rect(10,20);
        Rect r1 = new Rect();

        r1.len = 10;
        r1.width = 20;

        Rect r2 = new Rect(r1);

        // r1.Rect();

        r2.dsplay();



        
    }
}