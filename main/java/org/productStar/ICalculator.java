package org.producStar;

import java.util.List;

public interface ICalculator {
    void setPrincipal(double principal);
    void setAnnualInterestRate(double annualInterestRate);
    void setYears(int years);
    void calculatePayments();
    void setDownPayment(double downPayment);
    double getTotalPayment();
    double getTotalInterest();
    double getOverPayment();
    List<Payment> getPaymentsSchedule();
}
