import java.util.Scanner;


public class currencyExchange2 {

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


        switch (country) {
            case "j","J" -> { resultThaiBhat = money * RATE_JAPAN;
                        IO.println(money+ "JPY =" + resultThaiBhat + "Baht");
            }
            case "v","V" -> { resultThaiBhat = money * RATE_VIETNAM;
                        IO.println(money + "VND = " + resultThaiBhat + "Baht");
            }
               default -> IO.print("You enter incorrect country"); 
        }
    }

}