package CodingWeekOne;

public class FizzBuzz_Finance_Edition {
    public static void main(String[] args) {
        tradeBuzz(15);
    }
    public static void tradeBuzz(int n){
        for(int i = 1; i<= n; i++){
            if(i % 3 == 0 && i % 5 == 0){
                System.out.print("HOLD ");
            }else if(i % 3 == 0){
                System.out.print("BUY, ");
            }else if(i % 5 == 0){
                System.out.print("SELL, ");
            }else{
                System.out.print(i+", ");
            }
        }
    }
}
