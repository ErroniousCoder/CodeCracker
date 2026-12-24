/*
 1. Private Inner Class
Assignment: Create a class BankAccount with fields accountNumber, balance, and methods to deposit and
withdraw money.
Inside this class, define a private inner class Transaction that stores transaction details like
transactionId, amount, and type (deposit or withdraw).
Every time a deposit or withdrawal is made, a Transaction object should be created.
Provide a method printTransactions() in BankAccount that uses the inner class to display the
history of all transactions.
 */

/**
 *
 * @author Abhijit Sinha
 */

interface CustomerOperation
{
   void transactionDetails();
    
}

class BankAccount
{
    int accountNumber;
    double balance;
    Transaction tr[];
    public BankAccount(int ac, double bal)
    {
        this.accountNumber=ac;
        this.balance=bal;
        tr=new Transaction[2];
        
    }
   void deposit(int ac, double amount)
    {
       
            if(this.accountNumber==ac)
            {

            //this.accountNumber=ac;
                this.balance+=amount;
                tr[0]=this.new Transaction(amount," $ Deposit $");
            //new Transaction(amount);;
            }
        
        
    }
    
   void withdraw(int ac, double amount)
    {
        if(this.accountNumber==ac)
        {
            balance-=amount;
            //return new Transaction(amount);
            //new Transaction(amount);
            tr[1]=this.new Transaction(amount," $ Withdrwal $ ");
        }
        else
        {
            System.out.println("...Accoubnt not found");
            //return null;
        }
    }
    
    private class Transaction implements CustomerOperation
    {
        int transId=1;
        private double amount;
        private String type; 
        
        public Transaction(double amount, String t)
        {
            this.transId=transId++;
            this.amount=amount;
            this.type=t;
        }
        public void transactionDetails()
        {
            System.out.println(".....The Accont and Transaction Details.....");
            System.out.println(" Operation Mode :"+type);
            System.out.println("Account Number : "+accountNumber+" Transaction Id : "+transId);
            System.out.println(" Ammount : "+amount);
            
        }
    }
    
    void printTransaction()
    {
        try
        {
            tr[0].transactionDetails();
            System.out.println(" \nBalance : "+balance);
        }
        catch(Exception e)
        {
            System.out.println("###Deposit not done yet###");
        }
        try
        {
            tr[1].transactionDetails();
            System.out.println(" \nBalance : "+balance);
        }
        catch(Exception e)
        {
            System.out.println("###Withdrawal not done yet###");
        }
    }
    
}



public class DriverInnerClass {
    
    public static void main(String[] a)
    {
        BankAccount bobj=new BankAccount(111,18000);
        //CustomerOperation []trn=new CustomerOperation[3];
        //trn[0]=bobj.deposit(111, 4000);
        //trn[0].transactionDetails();
        bobj.deposit(111, 4000);
        bobj.withdraw(111, 10000);
        bobj.printTransaction();
        bobj.deposit(111, 500);
        bobj.printTransaction();
        
    }
    
}
