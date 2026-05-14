package banksystem;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Tài khoản vãng lai.
 */
public final class CheckingAccount extends Account {
  /** Logger cho CheckingAccount. */
  private static final Logger LOGGER = LoggerFactory.getLogger(CheckingAccount.class);

  /**
   * Khởi tạo tài khoản vãng lai.
   *
   * @param accountNumber số tài khoản
   * @param balance số dư ban đầu
   */
  public CheckingAccount(final long accountNumber, final double balance) {
    super(accountNumber, balance);
  }

  @Override
  public void deposit(final double amount) {
    double initialBalance = getBalance();
    try {
      doDepositing(amount);
      double finalBalance = getBalance();
      Transaction t = new Transaction(
          Transaction.TYPE_DEPOSIT_CHECKING,
          amount,
          initialBalance,
          finalBalance);
      addTransaction(t);
      LOGGER.info("Nạp tiền vãng lai thành công. Số tiền: {}", amount);
    } catch (BankException e) {
      LOGGER.error("Lỗi khi nạp tiền vãng lai: {}", e.getMessage(), e);
    }
  }

  @Override
  public void withdraw(final double amount) {
    double initialBalance = getBalance();
    try {
      doWithdrawing(amount);
      double finalBalance = getBalance();
      Transaction t = new Transaction(
          Transaction.TYPE_WITHDRAW_CHECKING,
          amount,
          initialBalance,
          finalBalance);
      addTransaction(t);
      LOGGER.info("Rút tiền vãng lai thành công. Số tiền: {}", amount);
    } catch (BankException e) {
      LOGGER.error("Lỗi khi rút tiền vãng lai: {}", e.getMessage(), e);
    }
  }
}
