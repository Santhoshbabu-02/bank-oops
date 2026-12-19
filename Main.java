import java.util.*;

class BankAccount
{
    private int accountNumber;
    private String accountHolderName;
    private double balance;

    BankAccount(int accountNumber, String accountHolderName, double balance)
    {
        if(balance < 0)
        {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }


     TransactionStatus deposit(double amount)
    {
        if(amount<=0)
        {
           
            return TransactionStatus.INVALID_AMOUNT;    
        }
        else
        {
            balance += amount;
            return TransactionStatus.SUCCESS;
        }
    }

    TransactionStatus withdraw(double amount)
    {
        if(amount<=0)
        {
            return TransactionStatus.INVALID_AMOUNT;
        }
        else if(amount > balance)
        {
            return TransactionStatus.INSUFFICIENT_BALANCE;
        }
        else
        {
            balance -= amount;
            return TransactionStatus.SUCCESS;
        }
    }
    void displayDetails()
    {
        System.out.println("Account number :" + accountNumber);
        System.out.println("Account holder name :" + accountHolderName);
        System.out.println("Balance :" + balance);
    }

    public double getBalance()
    {
        return balance;
    }
    public int getAccountNumber()
    {
        return accountNumber;
    }
    

}

class SavingsAccount extends BankAccount
{
    SavingsAccount(int accountNumber, String accountHolderName, double balance)
    {
        super(accountNumber, accountHolderName, balance);
    }
    @Override 
    TransactionStatus withdraw(double  amount)
    {
        if(amount<=0)
            return TransactionStatus.INVALID_AMOUNT;
        else if(amount>getBalance()-1000)
            return TransactionStatus.INSUFFICIENT_BALANCE;
        else
        {
            return super.withdraw(amount);
            
        }
            
    }
}

class CurrentAccount extends BankAccount
{
    CurrentAccount(int accountNumber, String accountHolderName, double balance)
    {
        super(accountNumber, accountHolderName, balance);
    }
}

enum AccountStatus
{
    SUCCESS,
    INVALID_BALANCE,
    ACCOUNT_ALREADY_EXISTS
}
enum TransactionStatus
{
    SUCCESS,
    INSUFFICIENT_BALANCE,
    INVALID_AMOUNT
}

class Bank
{
    private ArrayList<BankAccount> accounts;

    Bank()
    {
        accounts = new ArrayList<>();
    }

    AccountStatus createSavingsAccount(int accountNumber, String name,double balance)
    {
        if(balance<1000)
        {
            return AccountStatus.INVALID_BALANCE;
        }
        SavingsAccount account=new SavingsAccount(accountNumber, name, balance);
        return addAccount(account);
    }

    AccountStatus createCurrentAccount(int accountNumber, String name,double balance)
    {
        CurrentAccount account=new CurrentAccount(accountNumber, name, balance);
        return addAccount(account);
    }

    AccountStatus addAccount(BankAccount account)
    {
        if(findAccount(account.getAccountNumber())!=null)
        {
            return AccountStatus.ACCOUNT_ALREADY_EXISTS;

        }
        else
        {
            accounts.add(account);
            return AccountStatus.SUCCESS;
        }
    }

    BankAccount findAccount(int findaccNum)
       {
            for(BankAccount acc : accounts)
            {
              if(acc.getAccountNumber() == findaccNum)
               {
                
                return acc;
               }
            }
               return null;
             

        }
}

public class Main
{
    static int readInt(Scanner sc)
        {
            while(!sc.hasNextInt())
            {
                System.out.println("Inavlid input.Enter again :");
                sc.next();
            }
            return sc.nextInt();
        }

        static double readDouble(Scanner sc)
        {
            while(!sc.hasNextDouble())
            {
                System.out.println("Invalid Number. Enter again :");
                sc.next();
            }
            return sc.nextDouble();
        }

    public static void main(String[] args)
    {
        Scanner sc= new Scanner(System.in);
        

        Bank bank =new Bank();

        String name;
        int newAccNum; 
        double initialBalance;
        int choice = 0;
        AccountStatus result;
        TransactionStatus transactionResult;
        
        System.out.println("welcome to the bank");
       
do
{
     System.out.println("1.Create saving account.\n2.Create Current Account.\n3.Find Account.\n4.Exit.");
        
        System.out.println("Enetr your choice");
         choice =readInt(sc);
         sc.nextLine();

        switch(choice)
        {
            case 1://create saving account
                System.out.println("your name :");
                name = sc.nextLine();
                System.out.println("Enter account number :");
                newAccNum = readInt(sc);
                System.out.println("minimum balance required is 1000! Enter your intial amount :");
                initialBalance = readDouble(sc);

                 result = bank.createSavingsAccount(newAccNum, name, initialBalance);
                  

                switch(result)
                {
                    case SUCCESS:
                        System.out.println("Saving account created successfully");
                        break;
                    
                    case INVALID_BALANCE:
                        System.out.println("Initial balance should be atleast  1000");
                        break;

                    case ACCOUNT_ALREADY_EXISTS:
                         System.out.println("Account number already exists");
                         break;

                    default:
                        System.out.println("Cannot create account.");
                        break;
                }
            break;



            case 2://create current account
                 System.out.println("your name :");
                name = sc.nextLine();
                System.out.println("Enter account number :");
                newAccNum = readInt(sc);
                System.out.println(" Enter your intial amount :");
                initialBalance = readDouble(sc);

                 result = bank.createCurrentAccount(newAccNum, name, initialBalance);
               

                switch(result)
                {
                    case SUCCESS:
                         System.out.println("Current account created successfully");
                         break;
                    case ACCOUNT_ALREADY_EXISTS:
                        System.out.println("Account number already exists");
                        break;
                    default:
                        System.out.println("Cannot create account.");
                        break;

                }
             break;

            case 3://find account
                System.out.println("Enetr the account number that to be find :");
                int findaccNum = readInt(sc);
                BankAccount account = bank.findAccount(findaccNum);
                  if(account!=null)
                     {
                        System.out.println("Account found");
                         int option;

            do
            {
                System.out.println("1.Deposit\n2.Withdraw\n3.Check Balance\n4.Display Details\n5.Exit");
                option = readInt(sc);
            
            switch(option)
            {
                case 1:
                    System.out.println("Deposit amount");
                    double amt=readDouble(sc);
                    transactionResult = account.deposit(amt);
                     
                    switch(transactionResult)
                    {
                        case SUCCESS:
                            System.out.println("Deposit successful");
                            break;
                        
                        case INVALID_AMOUNT:
                            System.out.println("Invalid amount to deposit");
                            break;

                    }

                    break;


                case 2:
                    System.out.println("Withdraw amount");
                    double amt1=readDouble(sc);
                    transactionResult=account.withdraw(amt1);
                      
                    switch(transactionResult)
                    {
                        case SUCCESS:
                            System.out.println("Withdrawal successful");
                            break;
                        case INSUFFICIENT_BALANCE:
                             System.out.println("Insufficient balance or minimum balance required");
                             break;
                        case INVALID_AMOUNT:
                            System.out.println("Enter valid amount to withdraw");
                            break;
                    }
                 break;


                case 3:
                    System.out.println("Balance is "+account.getBalance());
                    break;


                case 4:
                    account.displayDetails();
                    break;


                case 5:
                    System.out.println("Exiting");
                    break;


                default:
                    System.out.println("Invalid choice");

            }
        }while(option!=5);
        }
        else
        {
            System.out.println("Account not found");
        }
                break;

            case 4:
                System.out.println("Exiting");
                break;
            default:
                System.out.println("Invalid choice");       



                
        }
    }while(choice!=4);
       
sc.close();
      

    }
}

// 3 account holders -> sandy, babu, keer