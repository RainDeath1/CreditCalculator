package org.producStar;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        double principal = readPositiveDouble(sc, "Введите сумму кредита:");
        double downPayment = readNonNegativeDouble(sc,"Введите первоначальный взнос:");
        double annualInterestRate = readPositiveDouble(sc,"Введите процентную ставку:");
        int years = readPositiveInt(sc, "Введите срок кредита в годах:");

        int paymentType = readPaymentType(sc);

        ICalculator calculator;

        if (paymentType == 1) {
            calculator = new AnnuityCalculator();
            calculator.setDownPayment(downPayment);
        } else {
            calculator = new DifferentiatedCalculator();
            calculator.setDownPayment(downPayment);
        }

        calculator.setPrincipal(principal);
        calculator.setAnnualInterestRate(annualInterestRate);
        calculator.setYears(years);

        calculator.calculatePayments();

        printSchedule(calculator);
        sc.close();
    }

    private static int readPaymentType(Scanner sc){
        while (true){
            System.out.println("Выберите вид платежа(1 - ануитетный, 2 - дифференцированный): ");
            if (sc.hasNextInt()){
                int type = sc.nextInt();
                if(type==1 || type==2){
                    return type;
                }
            }else {sc.next();}
            System.out.println("Ошибка! Введите 1 или 2.");
        }
    }
    private static double readPositiveDouble(Scanner sc, String message){
        while (true){
            System.out.println(message);
            if(sc.hasNextDouble()){
                double value = sc.nextDouble();
                if(value>0){
                    return value;
                } else {
                    sc.next();
                }
            }
            System.out.println("Ошибка! Введите положительное число.");
        }
    }
    private static double readNonNegativeDouble(Scanner sc, String message){
        while (true){
            System.out.println(message);
            if(sc.hasNextDouble()){
                double value = sc.nextDouble();
                if(value>=0){
                    return value;
                } else {
                    sc.next();
                }
            }
            System.out.println("Ошибка! Введите положительное число >= 0");
        }
    }

    private static int readPositiveInt(Scanner sc, String message){
        while (true){
            System.out.println(message);
            if(sc.hasNextInt()){
                int value = sc.nextInt();
                if(value>0){
                    return value;
                } else {
                    sc.next();
                }
            }
            System.out.println("Ошибка! Введите положительное цклое число ");
        }
    }

    private static void printSchedule(ICalculator calculator){
        System.out.println("График платежей:");
        for (Payment payment : calculator.getPaymentsSchedule()){
            System.out.printf("Месяц: %d, Платеж по основному долгу: %.2f,Процентный платеж: %.2f, Общий платеж: %.2f%n",
                    payment.getMonth(),payment.getPrinciplePayment(),payment.getInterestPayment(),payment.getTotalPayment());
        }
        System.out.printf("Общая сумма выплат: %.2f%n", calculator.getTotalPayment());
        System.out.printf("Общая сумма процентов: %.2f%n", calculator.getTotalInterest());
        
    }

}