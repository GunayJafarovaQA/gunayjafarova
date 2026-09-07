package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CashLoanPage;
import pages.HomePage;

public class CashLoanCalculatorTest extends BaseTest {

    @Test(description = "Kredit kalkulyatoru: 5050 AZN / 10 ay / 5% -> 530.57 AZN aylıq ödəniş")
    public void verifyMonthlyPayment_5050_10months_5percent() {

        HomePage home = new HomePage(driver);
        home.open();
        home.goToCashLoan();

        CashLoanPage cashLoan = new CashLoanPage(driver);
        cashLoan.setAmount(5050);
        cashLoan.setPeriod(10);
        cashLoan.setInterestRate(5);

        String actual = cashLoan.getMonthlyPayment();
        System.out.println("Test1 actual: " + actual);

        Assert.assertTrue(actual.contains("530.57"),
                "Aylıq ödəniş 530.57 AZN olmalı idi, faktiki: " + actual);
    }

    @Test(description = "Kredit kalkulyatoru: 10000 AZN / 24 ay / 12% -> TODO AZN aylıq ödəniş")
    public void verifyMonthlyPayment_10000_24months_12percent() {

        HomePage home = new HomePage(driver);
        home.open();
        home.goToCashLoan();

        CashLoanPage cashLoan = new CashLoanPage(driver);
        cashLoan.setAmount(10000);
        cashLoan.setPeriod(24);
        cashLoan.setInterestRate(12);

        String actual = cashLoan.getMonthlyPayment();
        System.out.println("Test2 actual: " + actual);

        String expected = "EXPECTED";
        Assert.assertTrue(actual.contains(expected),
                "Aylıq ödəniş " + expected + " AZN olmalı idi, faktiki: " + actual);
    }

    @Test(description = "Kredit kalkulyatoru: 2000 AZN / 6 ay / 8% -> TODO AZN aylıq ödəniş")
    public void verifyMonthlyPayment_2000_6months_8percent() {

        HomePage home = new HomePage(driver);
        home.open();
        home.goToCashLoan();

        CashLoanPage cashLoan = new CashLoanPage(driver);
        cashLoan.setAmount(2000);
        cashLoan.setPeriod(6);
        cashLoan.setInterestRate(8);

        String actual = cashLoan.getMonthlyPayment();
        System.out.println("Test3 actual: " + actual);

        String expected = "EXPECTED";
        Assert.assertTrue(actual.contains(expected),
                "Aylıq ödəniş " + expected + " AZN olmalı idi, faktiki: " + actual);
    }
}