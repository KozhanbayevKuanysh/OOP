package lab2.problem3.app;

import lab2.problem3.model.*;

public class Main3 {
    public static void main(String[] args) {
        Bank bank = new Bank();

        SavingsAccount s = new SavingsAccount(1001, 0.05);
        CheckingAccount c = new CheckingAccount(1002);
        bank.openAccount(s);
        bank.openAccount(c);

        s.deposit(1000);
        c.deposit(500);
        c.withdraw(100);
        c.withdraw(50);
        c.deposit(200);
        
        bank.update();
        s.print();
        c.print();
    }
}