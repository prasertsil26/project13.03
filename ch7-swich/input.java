import com.npru.se.Hello;
import java.util.Scanner;

public class input {

public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    System.out.println("Please Enter Number : ");
    int Number = sc.nextInt();

    System.out.println("You input Number : " + Number);

    sc.close();

    Hello greet = new Hello();
    greet.greeting();
    greet.greetingVietnam();
    //greet.greetingThailand();

    greet.greetingLao();
    String resultJapan = greet.greetingJapan();
    IO.println(resultJapan);
}



}