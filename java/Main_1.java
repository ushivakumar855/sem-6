//1
class Rectangle{
    int height;
    int width;

    Rectangle(int height, int width) {
        this.height = height;
        this.width = width;
    }

    String getName(){
        String person = "shiva";
        return person;
    }

    int get_height(){
        return this.height;
         
    }
    

    int get_width(){
        return this.width;
    }
    
    void print_area(){
        System.out.println(this.height*this.width);
    }
    
}

class Main{
    public static void main(String[] args){
        Rectangle rect = new Rectangle(10,20);
        System.out.println(rect.get_height());
        System.out.println(rect.get_width());
        System.out.println(rect.getName());

        rect.print_area();
    }
}