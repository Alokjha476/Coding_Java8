package com.knowledge.design_patterns;
interface Payment1{
    void pay();
}

class UPI implements Payment1{

    @Override
    public void pay() {
        System.out.println("UPI payment");
    }


}

class  PhonePay implements Payment1 {
    @Override
    public void pay() {
        System.out.println("PHONE pay");


    }
}
// Create the object responsibility to this class how?
class FactoryClass{
    public static Payment1 getPayment(String type){
        if (type.equals("UPI")){
            return new UPI();
        }else if (type.equals("PhonePay")){
            return new PhonePay();
        }
        throw new IllegalArgumentException();
    }

}

public class Factory {
    public static void main(String[] args) {

        Payment1 payment1 = FactoryClass.getPayment("UPI");
        payment1.pay();
        Payment1 payment2 = FactoryClass.getPayment("PhonePay");
        payment2.pay();

    }
}
