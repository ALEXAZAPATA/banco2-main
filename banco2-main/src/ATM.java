import java.util.ArrayList;

public class ATM {

    public static boolean deposit(Account account, ArrayList<Double> bills){
        double total = countBills(bills);  

        if (total < 200) {
            System.out.println("El depósito mínimo es $200");
            return false;
        }

        account.deposit(total);
        return true;
    }

    public static boolean withdraw(Account account, double amount){

        if (amount % 100 != 0) {
            System.out.println("Solo se permiten múltiplos de 100");
            return false;
        }

        account.withdraw(amount);
        return true;
    }

    public static double countBills(ArrayList<Double> bills){
        double sum = 0;

        for (Double billValue : bills) {
            sum += billValue;
        }

        return sum;
    }
}