package com.IND.GovSchemes;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Bank {

    private static final Logger log = LoggerFactory.getLogger(Bank.class);
    private Map<String,Account> accounts  = new HashMap<>();

    public boolean findAccount(String email){
        if(accounts.containsKey(email)) return true;
        return false;
    }
    private int choice;
    private  void createAccount(){
        System.out.println("Thank you for choosing us");
        String email , password , name;
        int balance;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your Name");
        name = input.nextLine();
        System.out.println("Enter your email");
        email = input.nextLine();
        System.out.println("Enter your password");
        password = input.nextLine();
        System.out.println("Congratulations! You have been created");
        System.out.println("Enter the amount you want to deposit");
        balance  = input.nextInt();
        Account acc = new Account(email , password , balance , name);
        accounts.put(email,acc);
        return;
    }

    /// //////////////////////////////////////////////////////////////

    private void loginmenu(Account acc){
        Scanner in = new Scanner(System.in);
        System.out.println("Welcome "+acc.getName());
        System.out.println("Select Your choice");
        System.out.println("\n 1.Transfer money \n 2.Check Balance \n 3. Change Password \n 4. Deposit money \n 5. Exit");
        int temp = in.nextInt();
        if(temp == 1){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter Amount to transfer");
            int amount = sc.nextInt();
            sc.nextLine();
            int senbalance = acc.getBalance();
            if(amount > senbalance){
                System.out.println("Insufficient Balance!");
                loginmenu(acc);
                return;
            }
            System.out.println("Enter reciver email");
            String recmail = sc.nextLine();
            if(accounts.containsKey(recmail)){
                Account recaccount = accounts.get(recmail);
                PaymentClass pay = new PaymentClass(amount , acc , recaccount);
                System.out.println("Remaining Balance: " + acc.getBalance());
                loginmenu(acc);
            }
            else{
                System.out.println("Reciever not found !");
                loginmenu(acc);
            }

        }
        else if(temp == 2){
            System.out.println(acc.getBalance());
            loginmenu(acc);
        }
        else if(temp == 3) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter new Password");
            String tpass = sc.nextLine();
            acc.setPassword(tpass);
            System.out.println("Password changed successfully");
            loginmenu(acc);
        }
        else if(temp == 4){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter Ammount to deposit");
            int ammount = sc.nextInt();
            int balance = acc.getBalance();
            ammount+=balance;
            int newamount =  acc.setBalance(ammount);
            System.out.println("Amount deposited successfully" + "New balance is " + newamount);
            loginmenu(acc);
        }
        else if(temp == 5){
            menu();
        }
    }

    /////////////////////////////////////////////////////


    private void login(){
        String email , password;
        System.out.println("Enter your email");
        Scanner input = new Scanner(System.in);
        email = input.nextLine();
        System.out.println("Enter your password");
        password = input.nextLine();
        if(accounts.containsKey(email)){
            Account acc = accounts.get(email);
            String pass = acc.getPassword();
            if(pass.equals(password)){
                loginmenu(acc);
            }
        }
        else{
            System.out.println("Invalid email or password");
            menu();
        }
    }

    private void menu(){
        System.out.println("Welcome to S Bank");
        System.out.println("Please select from the menu");
        System.out.println("1.Create Account");
        System.out.println("2.Login");
        System.out.println("3.Exit");
        Scanner sc = new Scanner(System.in);
        choice = sc.nextInt();
        if(choice == 1){
            createAccount();
            menu();
        }
        else if(choice == 2){
            login();
        }
        else if(choice == 3){
            System.out.println("Good Bye!");
            return;
        }
    }

    Bank(){
       menu();
    }
}
