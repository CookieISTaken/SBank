package com.IND.GovSchemes;

import com.IND.GovSchemes.Account;
import com.IND.GovSchemes.Bank;

import java.util.Scanner;

public class PaymentClass {

    public PaymentClass(int amount, Account acc, Account recaccount) {
          int senbalance = acc.getBalance();
          acc.setBalance(senbalance - amount);
          int recbalance = recaccount.getBalance();
          recaccount.setBalance(recbalance + amount);
          System.out.println("Transfer Complete!");
    }
}
