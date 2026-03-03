import java.util.ArrayList;

public class Account {
    private static int nextInt = 1;
    private final int accountNumber;
    private String name;
    private String NIP;
    private double saved;
    private ArrayList<Transaction> transactionHistory;

    public Account(String name, String NIP){
        this.accountNumber = nextInt++;
        this.name = name;
        this.NIP = NIP;
        this.saved = 0.0;
        this.transactionHistory = new ArrayList<>();
    }

    public void registerTransaction(double amount){
        Transaction transaction = new Transaction(amount);
        transactionHistory.add(transaction);
    }

    public void deposit(double amount){
        if (amount <= 0) {
            System.out.println("Cantidad inválida");
            return;
        }

        this.saved += amount;
        registerTransaction(amount);
    }

    public void withdraw(double amount){
        if (amount > saved) {
            System.out.println("Fondos insuficientes");
            return;
        }

        this.saved -= amount;
        registerTransaction(amount * -1);
    }

    public void payService(double amount){
        if (amount > saved) {
            System.out.println("Fondos insuficientes");
            return;
        }

        this.saved -= amount;
        registerTransaction(amount * -1);
        System.out.println("Servicio pagado correctamente");
    }

    public double getSaved(){
        return this.saved;
    }

    public ArrayList<Transaction> getTransactionHistory(){
        return this.transactionHistory;
    }
}