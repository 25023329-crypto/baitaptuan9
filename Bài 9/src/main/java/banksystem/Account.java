package banksystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Lớp trừu tượng đại diện cho một tài khoản.
 */
public abstract class Account {
  /** Logger cho Account. */
  private static final Logger LOGGER = LoggerFactory.getLogger(Account.class);

  /** Loại tài khoản vãng lai. */
  public static final String CHECKING_TYPE = "CHECKING";
  /** Loại tài khoản tiết kiệm. */
  public static final String SAVINGS_TYPE = "SAVINGS";

  private long accountNumber;
  private double balance;
  protected List<Transaction> transactionList;

  /**
   * Khởi tạo tài khoản.
   *
   * @param accountNumber số tài khoản
   * @param balance số dư ban đầu
   */
  public Account(final long accountNumber, final double balance) {
    this.accountNumber = accountNumber;
    this.balance = balance;
    this.transactionList = new ArrayList<>();
  }

  /**
   * Lấy số tài khoản.
   *
   * @return số tài khoản
   */
  public long getAccountNumber() {
    return accountNumber;
  }

  /**
   * Cập nhật số tài khoản.
   *
   * @param newAccountNumber số tài khoản mới
   */
  public void setAccountNumber(final long newAccountNumber) {
    this.accountNumber = newAccountNumber;
  }

  /**
   * Lấy số dư.
   *
   * @return số dư
   */
  public double getBalance() {
    return balance;
  }

  /**
   * Cập nhật số dư.
   *
   * @param newBalance số dư mới
   */
  protected void setBalance(final double newBalance) {
    this.balance = newBalance;
  }

  /**
   * Lấy danh sách giao dịch.
   *
   * @return danh sách giao dịch
   */
  public List<Transaction> getTransactionList() {
    return transactionList;
  }

  /**
   * Cập nhật danh sách giao dịch.
   *
   * @param newTransactionList danh sách mới
   */
  public void setTransactionList(final List<Transaction> newTransactionList) {
    if (newTransactionList == null) {
      this.transactionList = new ArrayList<>();
    } else {
      this.transactionList = newTransactionList;
    }
  }

  /**
   * Nạp tiền vào tài khoản.
   *
   * @param amount số tiền nạp
   */
  public abstract void deposit(double amount);

  /**
   * Rút tiền từ tài khoản.
   *
   * @param amount số tiền rút
   */
  public abstract void withdraw(double amount);

  /**
   * Thực hiện logic nạp tiền.
   *
   * @param amount số tiền nạp
   * @throws InvalidFundingAmountException nếu số tiền không hợp lệ
   */
  protected void doDepositing(final double amount) throws InvalidFundingAmountException {
    if (amount <= 0) {
      throw new InvalidFundingAmountException(amount);
    }
    balance += amount;
  }

  /**
   * Thực hiện logic rút tiền.
   *
   * @param amount số tiền rút
   * @throws BankException nếu giao dịch không hợp lệ
   */
  protected void doWithdrawing(final double amount) throws BankException {
    if (amount <= 0) {
      throw new InvalidFundingAmountException(amount);
    }
    if (amount > balance) {
      throw new InsufficientFundsException(amount);
    }
    balance -= amount;
  }

  /**
   * Thêm một giao dịch.
   *
   * @param transaction giao dịch
   */
  public void addTransaction(final Transaction transaction) {
    if (transaction != null) {
      transactionList.add(transaction);
    }
  }

  /**
   * Lấy lịch sử giao dịch.
   *
   * @return chuỗi lịch sử
   */
  public String getTransactionHistory() {
    StringBuilder sb = new StringBuilder();
    sb.append("Lịch sử giao dịch của tài khoản ")
        .append(accountNumber)
        .append(":\n");

    for (int i = 0; i < transactionList.size(); i++) {
      sb.append(transactionList.get(i).getTransactionSummary());
      if (i < transactionList.size() - 1) {
        sb.append("\n");
      }
    }

    LOGGER.debug("Đã lấy lịch sử cho tài khoản: {}", accountNumber);
    return sb.toString();
  }

  /**
   * Phương thức gây lỗi Checkstyle.
   *
   * @param badParamName tham số sai định dạng
   */
  public void intentionalCheckstyleError(int badParamName) {
    int a = 1;
    LOGGER.error("Intentional Error with bad param: {}", badParamName);
  }

  @Override
  public boolean equals(final Object obj) {
    if (this == obj) {
      return true;
    }
    if (!(obj instanceof Account)) {
      return false;
    }
    Account other = (Account) obj;
    return this.accountNumber == other.accountNumber;
  }

  @Override
  public int hashCode() {
    return Objects.hash(accountNumber);
  }
}