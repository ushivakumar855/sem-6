class Method{

    // int static add(int a , int b){
    //     return a+b;
    // }

    int add(int a , int b){
        return a+b;
    }

    static void greet(){
     System.out.println("Happy Monday");   
    }

    public static void main(String[] args){
        greet();
        // int sum = add(1,8);
        // System.out.println("sum : "+ sum);

        Method s1 = new Method();
        int sum = s1.add(1,8);
        System.out.println("sum : "+ sum);

    }
}