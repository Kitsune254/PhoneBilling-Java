import java.sql.Time;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Scanner;

public class Billing_2 {
    public static void main(String []args){
        Scanner scanner = new Scanner(System.in);
        LocalTime time = LocalTime.now();

        LocalTime day = LocalTime.of(6, 0);
        LocalTime night = LocalTime.of(18, 0);

        System.out.println("Select the network type [Same / Different]");
        String network = scanner.nextLine().toLowerCase();

        System.out.println("Enter the duration of the call in minutes: ");
        int duration = scanner.nextInt();

        int amount;
        double bill;

//        Same Network
        if (network.equals("same")){
//            Morning
            if (time.isAfter(day) && time.isBefore(night)){
                if (duration > 2){
                    amount = 4 * duration;
                    bill = amount + (0.16 * amount);
                    System.out.println("The cost of your call is " +bill+ " Ksh.");
                } else {
                    amount = 4 * duration;
                    System.out.println("The cost of your call is " +amount+ " Ksh.");
                }
//            Night
            }else{
                if (duration > 2){
                    amount = 3 * duration;
                    bill = amount + (0.16 * amount);
                    System.out.println("The cost of your call is " +bill+ " Ksh.");
                } else {
                    amount = 3 * duration;
                    System.out.println("The cost of your call is " +amount+ " Ksh.");
                }
            }
//        Different Network
        } else {
            if (duration > 2){
                amount = 5 * duration;
                bill = amount + (0.16 * amount);
                System.out.println("The cost of your call is " +bill+ " Ksh.");
            } else {
                amount = 5 * duration;
                System.out.println("The cost of the call is " +amount+ " Ksh.");
            }
        }
    }
}
