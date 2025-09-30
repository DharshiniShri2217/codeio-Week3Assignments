class BankAccount {
    int AccountNO=12345;
    int Balance=100000;
    BankAccount(){

    }
    BankAccount(int Balance){
        this.Balance=Balance;
    }
    int Deposit(double Amount){
        Balance+=Amount;
        return Balance;
    }
    int Withdraw(double Amount){
        Balance-=Amount;
        return Balance;
    }
}
class Bank{
    public static void main(String[] args) {
        BankAccount b1=new BankAccount();
        BankAccount b2=new BankAccount(100000);
        System.out.println(b1.Deposit(2000));
        System.out.println(b1.Withdraw(2000));

    }
}
