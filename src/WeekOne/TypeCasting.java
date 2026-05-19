package WeekOne;

public class TypeCasting {
    public static void main(String[] args) {
        //Widening(implicit)Automatic -safe no data loss
        int i = 100;
        double d = i; //int -> double: automatic
        long l = i;   //int -> long: automatic

        //Narrowing(explicit) -may lose data
        double price = 9.99;
        int rounded = (int)price; //9 decimal dropped
        System.out.println(rounded);

        //String => number conversion
        String s = "42";
        int num = Integer.parseInt(s);// String -> int
        System.out.println(num);
        double dbl = Double.parseDouble("3.14"); // String -> double
        double dbl2 = 3.14; // double
        String back = String.valueOf(num); // int -> String
        System.out.println(back);
        String also = num + ""; //Shorthand trick

    }
}
