package org.producStar;

public class Payment {
    private final int month;
    private final double principlePayment;
    private final double interestPayment;
    private final double totalPayment;

    public Payment(int month, double principlePayment, double interestPayment){
        this.month = month;
        this.principlePayment = principlePayment;
        this.interestPayment = interestPayment;
        this.totalPayment = principlePayment + interestPayment;
    }

    public int getMonth(){
        return month;
    }

    public double getPrinciplePayment(){
        return principlePayment;
    }

    public double getInterestPayment(){
        return interestPayment;
    }

    public double getTotalPayment(){
        return totalPayment;
    }
}
