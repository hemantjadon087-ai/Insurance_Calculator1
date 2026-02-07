import java.util.Scanner;

public class Calculator {

    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.print("Enter Domestic/Commercial-> ");
        String s=input.next();
        System.out.print("Enter amount->");
        double amount=input.nextInt();
        System.out.print("Enter previous Claim->");
        int preClaim=input.nextInt();
        double rate=0;
        double processing=0;
        double bonus=0;

        if(s.equals("Domestic")){
            if(amount<100000){
                rate=0.3/100;
            }else{
                rate=0.25/100;
            }
            processing=50;

            if(preClaim==0){
                bonus=10.0/100;
            }
        }else if(s.equals("Commercial")){
            if(amount<250000){
                rate=0.5/100;
            }else{
                rate=0.75/100;
            }
            processing=80;

            if(preClaim==0){
                bonus=15.0/100;
            }
        }
        double premium=amount*rate;
        premium=premium+processing;
        double discount=premium*bonus;
        double FinalPremium=premium-discount;
        System.out.printf("Final Insurance->"+"%.2f",FinalPremium);
    }
}
