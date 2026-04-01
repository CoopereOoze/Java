package ex_3_2;

public class BankAccount {
    private final String accountNumber;
    private double balance;
    private final String owner;
    private int failedAttempts;
    private boolean blocked;
    private String pin;

    public BankAccount(String accountNumber, String owner, String pin, double initialBalance) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.pin = pin;
        this.balance = Math.max(0, initialBalance);
        this.failedAttempts = 0;
        this.blocked = false;
    }

    public void withdraw(String enteredPin, double amount) {
        if (blocked) {
            System.out.println("Счёт заблокирован. Обратитесь в банк.");
            return;
        }

        if (!pin.equals(enteredPin)) {
            failedAttempts++;
            System.out.println("Неверный PIN. Попытка " + failedAttempts + " из 3");
            if (failedAttempts >= 3) {
                blocked = true;
                System.out.println("Счёт заблокирован за 3 неверные попытки");
            }
            return;
        }

        failedAttempts = 0;

        if (amount <= 0) {
            System.out.println("Сумма должна быть положительной");
            return;
        }

        if (amount > balance) {
            System.out.println("Недостаточно средств");
            return;
        }

        balance -= amount;
        System.out.printf("Снято %.2f. Остаток: %.2f%n", amount, balance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Сумма должна быть положительной");
            return;
        }
        balance += amount;
        System.out.printf("Внесено %.2f. Остаток: %.2f%n", amount, balance);
    }

    public boolean validatePin(String enteredPin) {
        if (blocked) return false;
        return pin.equals(enteredPin);
    }

    public String getMaskedBalance() {
        if (balance > 100000) {
            return "*****";
        }
        return String.format("%.2f", balance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwner() {
        return owner;
    }

    public boolean isBlocked() {
        return blocked;
    }

    @Override
    public String toString() {
        String status = blocked ? " [ЗАБЛОКИРОВАН]" : "";
        return String.format("Счёт %s (владелец: %s) - баланс: %s%s",
                accountNumber, owner, getMaskedBalance(), status);
    }

    // Тестирование
    public static void main(String[] args) {
        BankAccount account = new BankAccount("1234567890", "Иван Петров", "1234", 150000);

        System.out.println(account);

        System.out.println("\n--- Попытка снять с неверным PIN ---");
        account.withdraw("0000", 1000);
        account.withdraw("0000", 1000);
        account.withdraw("0000", 1000);

        System.out.println("\n--- После блокировки ---");
        System.out.println(account);
        account.withdraw("1234", 500);

        System.out.println("\n--- Новый счёт для проверки ---");
        BankAccount account2 = new BankAccount("9876543210", "Мария Сидорова", "5678", 50000);
        System.out.println(account2);
        account2.withdraw("5678", 10000);
        account2.deposit(5000);
        account2.withdraw("5678", 60000);
    }
}