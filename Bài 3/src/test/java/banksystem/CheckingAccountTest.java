package banksystem;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CheckingAccountTest {

    @Test
    void testDepositSuccess() {
        CheckingAccount account = new CheckingAccount(12345, 1000.0);
        account.deposit(500.0);
        assertEquals(1500.0, account.getBalance(), "Balance should be 1500.0 after depositing 500.0");
    }

    @Test
    void testWithdrawSuccess() {
        CheckingAccount account = new CheckingAccount(12345, 1000.0);
        account.withdraw(200.0);
        assertEquals(800.0, account.getBalance(), "Balance should be 800.0 after withdrawing 200.0");
    }

    // Cố tình tạo một test case lỗi để kiểm chứng CI/CD thất bại
    @Test
    void testIntentionalFailureToDemonstrateCI() {
        CheckingAccount account = new CheckingAccount(12345, 1000.0);
        account.deposit(100.0);
        // Cố tình assert sai số dư mong muốn để test thất bại, build hỏng trên Github Actions
        assertEquals(9999.0, account.getBalance(), "INTENTIONAL FAILURE: Expected balance to be 9999.0 but it should actually be 1100.0");
    }
}
