package Interfaces;

import javax.smartcardio.Card;

interface Payment
{
    double PLATFORM_FEE = 2.0;

    void pay(double amount);

    default void generateReceipt(double amount)
    {
        logTransaction(amount);
        System.out.println("Receipt generated for rs " + amount);
    }

    static void paymentInfo()
    {
        System.out.println("Payment system supports multiple payment methods");
    }

    private void logTransaction(double amount)
    {
        System.out.println("Logging transaction of rs " + amount);
    }

}
interface Refundable
{
    void refund(double amount);
}

class UPI implements Payment , Refundable
{
    @Override
    public void pay(double amount)
    {
        System.out.println("Paid Rs" + amount + " using UPI");
    }

    @Override
    public void refund(double amount)
    {
        System.out.println("Refunded...! rs " + amount + " to UPI");
    }
}
class Card1 implements Payment , Refundable
{
    @Override
    public void pay(double amount)
    {
        System.out.println("Paid Rs" + amount + " using Card");
    }

    @Override
    public void refund(double amount)
    {
        System.out.println("Refunded...! rs " + amount + " to Card");
    }
}
public class Sample {
    public static void main(String[] args) {
        Payment upi = new UPI();
        upi.pay(2000);
        upi.generateReceipt(2000);
        System.out.println();
        Payment card = new Card1();
        card.pay(2000);
        card.generateReceipt(2000);
        System.out.println();

        Payment.paymentInfo();
    }
}
