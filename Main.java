import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Please enter your previous 4 freestyle swims!");
        double time1 = scan.nextDouble();
        double time2 = scan.nextDouble();
        double time3 = scan.nextDouble();
        double time4 = scan.nextDouble();
        if (time1 > 0 && time2 > 0 && time3 > 0 && time4 > 0)
        {
        double average = (time1 + time2 + time3 + time4) /4.0; 
        System.out.println("Your average time is " + average);
            double best = time1;
            if (time2 < best) {
                best = time2;
            }
            if (time3 < best) {
                best = time3;
            }
            if (time4 < best) {
                best = time4;
            }
            System.out.println("Your best time is " + best);
        }
        else 
        {
        System.out.println("You entered in times that are not possible!");
        }
    }
}
