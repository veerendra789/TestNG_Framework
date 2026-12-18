package com.veeva;

import java.util.ArrayList;
import java.util.List;
class LimitExceededException extends Exception{
    LimitExceededException(String msg){
        super(msg);
    }
}
abstract class LibraryItem {
    private int id;
    private String title;
    private boolean available;
    abstract int getLoanDays();
    abstract double calculateFine(int dayslate);
    int loandays;
    double fine;
    LibraryItem(int loandays,double fine){
        this.fine=fine;
        this.loandays=loandays;
    }
    void setid(int id){
        this.id=id;
    }
    void setTitle(String title){
        this.title=title;
    }
    int getid(){
        return id;
    }
    String gettitle(){
        return title;
    }
    boolean getavailable(){
        return available;
    }
    void checkin(){
        if(available==true) throw new IllegalStateException("This is already checkedin");
            available=true;

    }
    void checkout(){
        if(available==false) throw new IllegalStateException("this is already checkedout");
        available=false;
    }
}
class Book extends LibraryItem{
    Book(int loandays,double fine){
        super(loandays, fine);
    }
    @Override
    int getLoanDays(){
        return loandays;
    }
    @Override
    double calculateFine(int dayslate) {
        return dayslate*fine;
    }

}
class Magzine extends LibraryItem{
    Magzine(int loandays,double fine){
        super(loandays,fine);
    }
    @Override
    int getLoanDays(){
        return loandays;
    }

    @Override
    double calculateFine(int dayslate) {
        return dayslate*fine;
    }
}
class Dvd extends LibraryItem{
    Dvd(int loandays,double fine){
        super(loandays, fine);
    }
    @Override
    int getLoanDays(){
        return loandays;
    }
    @Override
    double calculateFine(int latedays){
        return latedays*fine;
    }
}
class Member{
    List<LibraryItem> items=new ArrayList<>();
    void borrowitem(LibraryItem item) throws LimitExceededException {
        if(items.size()>=3) throw new LimitExceededException("your limit exceeded");
        items.add(item);
    }
    double returnitem(String item, int latedays){
        items.remove(item);
        return 0;
    }
}
class main{
    public static void main(String[] args) {
        Member m1=new Member();
        Book book =new Book(14,2);
        book.setid(1);
        book.setTitle("Mathmatics");
        Magzine mag=new Magzine(10,1);
        mag.setid(2);
        mag.setTitle("veerendra");
        Dvd dvd=new Dvd(3,5);
        dvd.setid(3);
        dvd.setTitle("vinay");
        Dvd dvd1=new Dvd(3,5);
        dvd1.setid(4);
        dvd1.setTitle("jaya");
        List<LibraryItem> items=new ArrayList<>();
        items.add(book);
        items.add(mag);
        items.add(dvd);
        items.add(dvd1);
        try {
            m1.borrowitem(dvd);
            m1.borrowitem(dvd1);
            m1.borrowitem(mag);
        }
        catch (LimitExceededException e){
            System.out.println("Your limit exceeded");
        }
        int f= (int) m1.returnitem("book",0);
        for(LibraryItem i:items){
            System.out.println(m1.items);
        }
    }
}