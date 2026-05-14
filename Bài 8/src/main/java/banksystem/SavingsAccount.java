package banksystem;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Tài khoản tiết kiệm - Lớp này thực thi các quy định về rút tiền và nạp tiền.
 */
public final class SavingsAccount extends Account {
  /** Logger cho SavingsAccount. */
  private static final Logger LOGGER = LoggerFactory.getLogger(SavingsAccount.class);

  /** Số tiền rút tối đa trong một lần. */
  public static final double MAX_WITHDRAW = 1000.0;
  /** Số dư tối thiểu cần duy trì. */
  public static final double MIN_BALANCE = 5000.0;

  /**
   * Khởi tạo tài khoản tiết kiệm.
   *
   * @param accountNumber số tài khoản
   * @param balance số dư ban đầu
   */
  public SavingsAccount(final long accountNumber, final double balance) {
    super(accountNumber, balance);
  }

  @Override
  public void deposit(final double amount) {
    LOGGER.debug("Giao dịch nạp tiền đang xử lý...");
    double initialBalance = getBalance();
    try {
      doDepositing(amount);
      double finalBalance = getBalance();
      Transaction t = new Transaction(
          Transaction.TYPE_DEPOSIT_SAVINGS,
          amount,
          initialBalance,
          finalBalance);
      addTransaction(t);
      LOGGER.info("Nạp tiền vào tài khoản {} thành công: +{}", getAccountNumber(), amount);
    } catch (BankException e) {
      LOGGER.error("Lỗi nạp tiền: {}", e.getMessage(), e);
    }
  }

  @Override
  public void withdraw(final double amount) {
    double initialBalance = getBalance();
    try {
      if (amount > MAX_WITHDRAW) {
        throw new InvalidFundingAmountException(amount);
      }
      if (initialBalance - amount < MIN_BALANCE) {
        throw new InsufficientFundsException(amount);
      }

      doWithdrawing(amount);
      double finalBalance = getBalance();

      Transaction t = new Transaction(
          Transaction.TYPE_WITHDRAW_SAVINGS,
          amount,
          initialBalance,
          finalBalance);
      addTransaction(t);

      LOGGER.info("[SAVINGS] Rút {} thành công. Số dư còn: {}", amount, finalBalance);
    } catch (BankException e) {
      LOGGER.error("Rút tiền bị lỗi: {}", e.getMessage(), e);
    }
  }
}