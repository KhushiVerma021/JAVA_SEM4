package Testpad_QuestionBank;
import java.util.*;
public class ClassCustomerAndBankAccount {
    static class Customer
    {
        private int ID;
        private String name;
        private char gender;
        Customer(int ID, String name, char gender){
            this.ID= ID;
            this.name=name;
            this.gender=gender;
        }
        public int getID(){
            return ID;
        }
        public String getName() {
            return name;
        }
        public char getGender(){
            return gender;
        }
        public String toString(){
            return name+"("+ID +")";
        }

    }

    static class BankAccount
    {
        private int ID;
        private Customer customer;
        private double balance;
        BankAccount(int ID, Customer customer, double balance){
            this.ID=ID;
            this.customer= customer;
            this.balance= balance;
        }
        public int getID(){
            return ID;
        }
        public Customer getCustomer(){
            return customer;
        }
        public double getBalance(){
            return balance;
        }
        public void setBalance(double balance){
            this.balance= balance;
        }
        public String toString(){
            return customer.toString()+ " balance=INR "+String.format("%.2f",balance);
        }
        public void deposit(double amt){
            balance+=amt;
        }
        public void withdraw(double amt){
            if(balance>=amt) {
                balance -= amt;
            }else {
                System.out.println("Insufficient balance");
            }
        }




    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int custId = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        char gender = sc.next().charAt(0);

        int accId = sc.nextInt();
        double balance = sc.nextDouble();

        double newBalance = sc.nextDouble();
        double depositAmt = sc.nextDouble();
        double withdraw1 = sc.nextDouble();
        double withdraw2 = sc.nextDouble();

        Customer c = new Customer(custId, name, gender);
        BankAccount acc = new BankAccount(accId, c, balance);

        // Outputs
        System.out.println(c.getID());
        System.out.println(c.getName());
        System.out.println(c.getGender());
        System.out.println(c);

        System.out.println(acc.getID());
        System.out.println(acc.getBalance());
        System.out.println(acc);

        acc.setBalance(newBalance);
        System.out.println(acc.getBalance());

        acc.deposit(depositAmt);
        System.out.println(acc.getBalance());

        acc.withdraw(withdraw1);
        System.out.println(acc.getBalance());

        acc.withdraw(withdraw2);
        System.out.println(acc.getBalance());
    }
}
