public class TestBankAccount {

    public static void main(String[] args) {
        BankAccount account = new BankAccount("001-2026", "Sergio Ramirez", 100000);

        System.out.println("Cuenta: " + account.getAccountNumber()
                + " | Titular: " + account.getAccountHolder()
                + " | Saldo: " + account.getBalance());

        boolean deposit1 = account.deposit(50000);
        System.out.println("Deposito de 50000 -> " + (deposit1 ? "Aceptado" : "Rechazado"));

        boolean deposit2 = account.deposit(-1000);
        System.out.println("Deposito de -1000 -> " + (deposit2 ? "Aceptado" : "Rechazado"));

        boolean withdraw1 = account.withdraw(30000);
        System.out.println("Retiro de 30000 -> " + (withdraw1 ? "Aceptado" : "Rechazado"));

        boolean withdraw2 = account.withdraw(1000000);
        System.out.println("Retiro de 1000000 (mayor al saldo) -> " + (withdraw2 ? "Aceptado" : "Rechazado"));

        boolean withdraw3 = account.withdraw(-500);
        System.out.println("Retiro de -500 -> " + (withdraw3 ? "Aceptado" : "Rechazado"));

        System.out.println("Saldo final: " + account.getBalance());
    }
}
