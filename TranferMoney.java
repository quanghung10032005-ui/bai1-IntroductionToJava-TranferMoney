import java.util.Scanner;

public class TranferMoney {
    public static void main(String[] args) {
        double money,
                rate;
        Scanner sc = new Scanner(System.in);
        System.out.println("Dollars :");
        money = sc.nextDouble();
        rate = 23000;
        double result = money * rate;
        System.out.println("VND :" + result);
    }
}