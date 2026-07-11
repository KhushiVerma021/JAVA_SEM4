package Testpad_QuestionBank;
import java.util.*;
public class CustomerAndBill {
    static class Customer {
        private int id;
        private String name;
        private int discount;

        public Customer(int id, String name, int discount) {
            this.id = id;
            this.name = name;
            this.discount = discount;
        }

        public int getID() {
            return id;
        }

        public String getName() {
            return name;
        }

        public int getDiscount() {
            return discount;
        }

        public void setDiscount(int discount) {
            this.discount = discount;
        }

        public String toString() {
            return name + "(" + id + ")";
        }
    }
    static class Bill {
        private int id;
        private Customer customer;
        private double amount;

        public Bill(int id, Customer customer, double amount) {
            this.id = id;
            this.customer = customer;
            this.amount = amount;
        }

        public int getID() {
            return id;
        }

        public Customer getCustomer() {
            return customer;
        }

        public void setCustomer(Customer c) {
            this.customer = c;
        }

        public double getAmount() {
            return amount;
        }

        public void setAmount(double amt) {
            this.amount = amt;
        }
        public int getCustomerID(){
            return customer.getID();
        }
        public String getCustomerName(){
            return customer.getName();
        }
        public int getCustomerDiscount(){
            return customer.getDiscount();
        }
        public double getFinalAmt(){
            return amount-(amount*customer.getDiscount()/100.0);
        }



    }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int custId = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();
            int discount = sc.nextInt();
            int newDiscount = sc.nextInt();

            int billId = sc.nextInt();
            double amount = sc.nextDouble();
            double newAmount = sc.nextDouble();

            Customer c = new Customer(custId, name, discount);
            c.setDiscount(newDiscount);

            Bill b = new Bill(billId, c, amount);
            b.setAmount(newAmount);

            // Output
            System.out.println(c.getID());
            System.out.println(c.getName());
            System.out.println(c.getDiscount());
            System.out.println(c);

            System.out.println(b.getID());
            System.out.println(b.getAmount());

            System.out.println(b.getCustomerName());
            System.out.println(b.getCustomerDiscount());

            System.out.println(b.getFinalAmt());
        }

}
