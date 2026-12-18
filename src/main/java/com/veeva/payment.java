package com.veeva;

import java.util.ArrayList;
import java.util.List;

class IllegalArgumentException extends Exception{
    IllegalArgumentException(String msg){
        super(msg);
    }
}
public abstract class payment{
    private int paymentid;
    private int amount;

    payment(int paymentid,int amount) throws IllegalArgumentException {
        if(amount<=0) throw new IllegalArgumentException("amount>=0");
        this.paymentid=paymentid;
        this.amount=amount;
    }
    int getid(){
        return paymentid;
    }
    int getamount() {
        return amount;
    }
    abstract double calculatefee();
    abstract String reciept();
}
interface Refundable{
    double refund();
}
class creditcardPayment extends payment implements Refundable{
    creditcardPayment(int id,int amount) throws IllegalArgumentException {
        super(1,2000);
    }
    @Override
    double calculatefee(){
        return getamount()*0.2;
    }
    String reciept(){
        int total= (int) (calculatefee()+getamount());
        String reciept="payment id "+getid()+"amount "+getamount()+"fee "+calculatefee()+"total "+total;
        return reciept;
    }
    @Override
    public double refund(){
        return getamount();
    }

}
class upiPayment extends payment implements Refundable{
    upiPayment(int id,int amount) throws IllegalArgumentException {
        super(2,2000);
    }
    @Override
    double calculatefee(){
        return getamount();
    }
    String reciept(){

        String reciept="payment id "+getid()+" amount "+getamount()+" fee "+calculatefee()+" total "+calculatefee();
        return reciept;
    }
    @Override
    public double refund(){
        return getamount();
    }
}
class WalletPayment extends payment{
    WalletPayment(int id,int amount) throws IllegalArgumentException {
        super(3,2000);
    }
    @Override
    double calculatefee(){
        return getamount()*0.5;
    }
    String reciept(){
        int total= (int) (calculatefee()+getamount());
        String reciept=" payment id "+getid()+" amount "+getamount()+" fee "+calculatefee()+" total "+total;
        return reciept;
    }
}
class Veeru{
    static void main(String[] args) throws IllegalArgumentException {
        List<payment>  paymentmethods =new ArrayList<>();
        creditcardPayment credit =new creditcardPayment(1,2000);
        credit.calculatefee();
        credit.reciept();
        upiPayment upi=new upiPayment(2,1000);
        upi.calculatefee();
        upi.reciept();
        WalletPayment wall=new WalletPayment(3,3000);
        wall.calculatefee();
        wall.reciept();
        paymentmethods.add(credit);
        paymentmethods.add(upi);
        paymentmethods.add(wall);
        for(payment i:paymentmethods){
            System.out.println(i.reciept());
        }
    }

}
