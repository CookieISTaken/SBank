package com.IND.GovSchemes;

public class Account {
        private String name , email , password;
        private int balance;

        Account(String email , String password , int balance , String name) {
            this.email = email;
            this.password = password;
            this.balance = balance;
            this.name = name;
        }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
            return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getBalance() {
        return balance;
    }

    public int setBalance(int balance) {
        this.balance = balance;
        return this.balance;
    }
}
