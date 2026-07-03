public class Main {
    public static void main(String[] args) {

        // Create a customer
        Customer customer = new Customer("Tumwine Hillary");

        // Create a savings account and a current account
        SavingsAccount savings = new SavingsAccount("SA001", 1000.0, 5.0); // 5% interest rate
        CurrentAccount current = new CurrentAccount("CA001", 500.0, 300.0); // 300 overdraft limit

        // Link accounts to the customer (aggregation)
        customer.addAccount(savings);
        customer.addAccount(current);

        System.out.println("===== Initial Statements =====");
        System.out.println(savings.generateStatement());
        System.out.println(current.generateStatement());

        // --- Deposits ---
        savings.deposit(200.0);
        current.deposit(100.0);

        System.out.println("\n===== After Deposits =====");
        System.out.println(savings.generateStatement());
        System.out.println(current.generateStatement());

        // --- Savings withdrawal tests ---
        System.out.println("\n===== Savings Withdrawal Tests =====");
        boolean result1 = savings.withdraw(300.0); // should succeed
        System.out.println("Withdraw 300 from savings: " + result1);
        System.out.println(savings.generateStatement());

        boolean result2 = savings.withdraw(5000.0); // should fail - would go below zero
        System.out.println("Withdraw 5000 from savings (should fail): " + result2);
        System.out.println(savings.generateStatement());

        // --- Savings interest ---
        savings.addInterest();
        System.out.println("\nAfter adding interest:");
        System.out.println(savings.generateStatement());

        // --- Current account withdrawal tests ---
        System.out.println("\n===== Current Account Withdrawal Tests =====");
        boolean result3 = current.withdraw(700.0); // 600 -> -100, within 300 overdraft, should succeed
        System.out.println("Withdraw 700 from current: " + result3);
        System.out.println(current.generateStatement());

        boolean result4 = current.withdraw(500.0); // would push beyond overdraft limit, should fail
        System.out.println("Withdraw 500 from current (should fail, exceeds overdraft): " + result4);
        System.out.println(current.generateStatement());

        // --- Customer total worth ---
        System.out.println("\n===== Customer Summary =====");
        System.out.println("Customer: " + customer.getName());
        System.out.println("Total Worth: " + customer.totalWorth());
    }
}