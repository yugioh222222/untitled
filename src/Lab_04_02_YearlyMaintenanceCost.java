public class Lab_04_02_YearlyMaintenanceCost
{
    static void main(String[] args)
    {
        double balance = 5000.00;
        double interestRate = .17;

        double monthlyInterestRate = balance * interestRate;
        balance += monthlyInterestRate;
        System.out.println( "Balance after one month is $" + balance);
        balance += monthlyInterestRate;
        System.out.println( "Balance after two months is $" + balance);

    }
}