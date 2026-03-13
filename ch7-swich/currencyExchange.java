import java.util.Scanner;


public class currencyExchange {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double resultThaiBhat;
        IO.print("Input your Money ");
        int money = input.nextInt();


        IO.print("Input Country to Exchagne Japan(Type j) or Vietnam(Type v) to thai (Baht) :");
        String country = input.next();

        //IO.printIn(money);
        //IO.printIn(country);

        final double RATE_VIETNAM = 0.0012;
        final double RATE_JAPAN = 0.20;

        if(country.equalsIgnoreCase("j")){
            resultThaiBhat = money * RATE_JAPAN;
            IO.print(money + "JPY = " + resultThaiBhat + "Baht");           
        }else if(country.equalsIgnoreCase("v")){
            resultThaiBhat = money * RATE_VIETNAM;
            IO.print(money + "VND = " + resultThaiBhat + "Baht");
        }
        else {
           IO.print("You enter incorect");
        }
             

    
    }

}
