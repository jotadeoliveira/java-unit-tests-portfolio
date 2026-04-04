package com.portfolio.service;

public class FinancialCalculator {

    // Calculates simple interest: principal * rate * time
    public double calculateSimpleInterest(double principal, double rate, double time) {
        if (principal < 0 || rate < 0 || time < 0) {
            throw new IllegalArgumentException("Values must not be negative");
        }
        return principal * rate * time;
    }

    // Calculates compound interest: principal * (1 + rate)^time - principal
    public double calculateCompoundInterest(double principal, double rate, int time) {
        if (principal < 0 || rate < 0 || time < 0) {
            throw new IllegalArgumentException("Values must not be negative");
        }
        return principal * Math.pow(1 + rate, time) - principal;
    }

    // Calculates the final amount after discount
    public double applyDiscount(double price, double discountPercent) {
        if (price < 0 || discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Invalid price or discount value");
        }
        return price - (price * discountPercent / 100);
    }

    // Calculates monthly installment value
    public double calculateInstallment(double totalAmount, int months) {
        if (totalAmount < 0) {
            throw new IllegalArgumentException("Total amount must not be negative");
        }
        if (months <= 0) {
            throw new IllegalArgumentException("Months must be greater than zero");
        }
        return totalAmount / months;
    }
}