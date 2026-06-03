public class Test{
    public static void main(){
        // Scanner sc = new Scanner(System.in);
        // System.out.println(sc);
        // float f = sc.nextFloat();
        // boolean f = sc.nextBoolean();
        // System.err.println(" : "+ f);

        // String first_name = sc.next();

        // System.err.println(first_name);
        // String last_name = sc.next();

        // System.err.println(last_name);
        // sc.close();

        // int n = sc.nextInt();

        // int[] arr = new int[n];

        // for(int i=0;i<n;i++){
        //     arr[i] = sc.nextInt();
        // }

        

        // int i =0;

        // while (i<n) { 
        //     arr[i] = sc.nextInt();
        //     i+=1;
        // }

        // // sc.close()

        // System.out.println("printing .. ");
        // for(int k:arr){
        //     System.out.print(k*k + " ");
        // }

        // float x = 5.6f;

        // float x = 10.5f;
        // int y = x;

        // System.out.println("y : "+y);


        // char ch = 'A';
        // int p = (int)ch;
        // System.out.println("p :"+p);
        // // char q = (char)p;
        // char q = p;
        // System.out.println("q :"+q);


        // int x = 10;

        // String str = String.valueOf(x);

        // System.out.println(str);

        // System.out.println("datatype of str :"+ str.getClass().getSimpleName());


        // String str2 = Integer.toString(x);
        // String str2 = Character.toString('A');
        // System.out.println("str 2 : "+str2);

        // System.out.println(str2.getClass().getSimpleName());


        // String str3 = "123";

        // Integer x = Integer.parseInt(str3);

        // System.out.println(x);

        // System.out.println(x.getClass());





        // String str3 = "123";

        // float x = Float.parseFloat(str3);

        // System.out.println(x);

        // System.out.println(x.getClass());



        // String s = "true";

        // boolean b = Boolean.parseBoolean(s);

        // System.out.println("b :"+b);


        // char ch = sc.next().charAt(0);

        // System.out.println("ch :"+ch);

        // float value = 10.0f;
        // System.out.println(((Object)value).getClass().getSimpleName());

        // int x = 10;
        // String str = "hi" + x;
        // System.out.println("x+str "+str+x);

        // String str = "123";
        // int x = Integer.parseInt(str);
        // System.out.println("x"+x);
        // System.out.println(((object)x).getClass().getSimpleName());
 
        // char ch = 'A';
        // byte b = 12;
        // System.out.println(((Object)(ch+b)).getClass().getSimpleName());

        // int to char

        // int num = 3;
        // Character ch = Character.forDigit(num, 10);
        // char ch = Character.forDigit(num, 10);

        // System.out.println(ch);
        // System.out.println("datatype : "+ch.getClass().getSimpleName());
        // System.out.println("datatype : "+((Object)ch).getClass().getSimpleName());






        // string methods

        // String str1 = "Hello ";
        // String str2 = "World!";

        // // System.out.println(str1+str2);
        // System.out.println(str2.concat(str1));

        // System.out.println("len of str1 : "+str1.length());

        // System.out.println("charAt(0) : "+str1.charAt(0));

        // String str1 = "shivaKumar";
        // System.out.println("substring str : "+str1.substring(5));

        // System.out.println("substring str at End : "+str1.substring(2)); // slicing at End, here 2 is the start index

        // String str1 = "shiva";
        // System.out.println("repeate str : "+ str1.repeat(0));
        // System.out.println("len of str1 "+str1.length());
        // str1 = str1.trim();                                        // trim leading and trialing zeroes
        // System.out.println("trim str : "+ str1.trim());

        // System.out.println("len of str1 "+str1.length());

        // str1 = str1.toLowerCase();
        // System.out.println("str1 : "+str1);

        // // str1 = str1.toUpperCase();
        // // System.out.println("str1 : "+str1);

        // boolean b1 = str1.startsWith("he");
        // boolean b2 = str1.endsWith("lloo");

        // System.out.println("str1.startsWith he : "+b1);
        // System.out.println("str1.endsWith lloo : "+b2);

        // str1 = str1.replace("he","ye");
        // System.out.println("str1 after replace : "+str1);

        // str1 = str1.replaceFirst("yello", "hello shiva");
        // System.out.println("str1 after replaceFirst : "+str1);




        // // String comparisons methods

        // String str3 = "Ram";
        // String str4 = "ram";


        // boolean b3 = str3.equals(str4);
        // System.out.println("str3 = str4 ? : "+ b3);

        // boolean b4 = str3.equalsIgnoreCase(str4);
        // System.out.println("str3 = str4 ingnoreCase? : "+ b4);

        // System.out.println("str3.compareTo(str4) : "+str3.compareTo(str4));
        // System.out.println("str3.compareToIgnoreCase(str4) : "+str3.compareToIgnoreCase(str4));





        //methods for chracters

        // Character ch = 'a';
        // System.out.println("isLetter : "+ Character.isLetter(ch));
        // System.out.println("isDigit : "+ Character.isDigit(ch));
        // System.out.println("isWhitespacce : "+ Character.isWhitespace(ch));
        // System.out.println("isUppercase : "+ Character.isUpperCase(ch));
        // System.out.println("toUppercase : "+ Character.toUpperCase(ch));
        // System.out.println("isLowerCase : "+ Character.isLowerCase(ch));
        // System.out.println("toLowerCase : "+ Character.toLowerCase(ch));

        // System.out.println("toString : "+ Character.toString(ch));

        // String Formating
        // String name = "Shiva";
        // int age = 12;

        // String msg = "Hi %s, Welcome to Object Oriented Programming";

        // System.out.println(String.format(msg,name));
        // System.out.printf("Hi %s,%d Welcome to Object Oriented Programming",name,age);

        //round of using string format


        // float f = 4.8f;
        // String msg = "%f";
        // String msg = "%.1f";
        // System.out.println(f);
        // System.out.println(String.format(msg,f));


        //relational operators

        // float a = 3.14f;
        // float a = 3f;

        // double b = 3.14;

        // long c = 3;

        // System.out.println(b==c);
        int num = -5;

        System.out.println(num%2);

    }
}