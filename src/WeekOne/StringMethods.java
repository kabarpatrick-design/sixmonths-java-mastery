package WeekOne;

public class StringMethods {
    public static void main(String[] args) {
        String name = "Alice";
        String greeting = "Hello " + name;// concatenation

        //Useful string method
        int len = name.length();//5
        String upper = name.toUpperCase();//ALICE
        String lower = name.toLowerCase();//alice
        boolean has = name.contains("lic");//true
        String sub = name.substring(1,3);//li
        int idx = name.indexOf("i");//2

        //String comparison -Never use == for strings!

        String a = "hello";
        String b = "hello";
        System.out.println(a.equals(b));
        System.out.println(a.equalsIgnoreCase("HELLO"));


        }

}
