package com.veeva;

import java.net.SocketOption;

class InsufficientBalanceException extends Exception{
    InsufficientBalanceException(String msg){
        super(msg);
    }
}
class BankAccount{
    int balance;
    void withdraw(int amount) throws InsufficientBalanceException {
        if(amount>balance) throw new InsufficientBalanceException("amount<=0");
        balance=balance-amount;
    }
}
class verru{
    static void main() {
        BankAccount bank=new BankAccount();
        try{
            bank.withdraw(500);
            System.out.println(bank.balance);
            bank.withdraw(1500);
            System.out.println(bank.balance);
        }
        catch(InsufficientBalanceException e){
            System.out.println("amount less than balance");
        }
        finally {
            System.out.println("Finally block");
        }
    }
}