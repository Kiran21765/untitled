import java.util.Scanner;
class bank
{
    int balance=100;
    public void deposit(int amount)
    {
        amount=amount+balance;
        System.out.println("amount"+  balance +"deposited");
        System.out.println("total balance is" + amount);
    }
    class bank1
    {
        public void withdraw(int amount)
        {
            if (amount<=balance)
            {
                balance= balance-amount;
                System.out.println(amount+" successfully");
                System.out.println("total balance" + balance);
            }
            else
            {
                System.out.println(" insufficent amount");
            }
        }

    }
}
public class method6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the aamount");
        int n = sc.nextInt();
        bank name=new bank();
        name.deposit(n);
        {
            System.out.println("Enter the amount");
            int b = sc.nextInt();
            bank name1=new bank();
            name.deposit(b);
        }
    }
}