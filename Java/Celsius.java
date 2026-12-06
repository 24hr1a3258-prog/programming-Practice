
import java.util.Scanner;
class Celsius{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int celsius=sc.nextInt();
        double fahrenheit=(celsius*9.0/5)+32;
        System.out.printf("%.1f",fahrenheit);
    }
}
