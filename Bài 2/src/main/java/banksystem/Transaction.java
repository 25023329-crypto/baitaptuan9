package banksystem;

import java.util.Locale;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Đại diện cho một giao dịch.
 */
public final class Transaction {
  /** Logger cho Transaction. */
  private static final Logger LOGGER = LoggerFactory.getLogger(Transaction.class);

  /** Loại giao dịch nạp tiền vãng lai. */
  public static final int TYPE_DEPOSIT_CHECKING = 1;
  /** Loại giao dịch rút tiền vãng lai. */
  public static final int TYPE_WITHDRAW_CHECKING = 2;
  /** Loại giao dịch nạp tiền tiết kiệm. */
  public static final int TYPE_DEPOSIT_SAVINGS = 3;
  /** Loại giao dịch rút tiền tiết kiệm. */
  public static final int TYPE_WITHDRAW_SAVINGS = 4;

  private int type;
  private double amount;
  private double initialBalance;
  private double finalBalance;

  /**
   * Khởi tạo giao dịch.
   *
   * @param type loại giao dịch
   * @param amount số tiền
   * @param initialBalance số dư ban đầu
   * @param finalBalance số dư cuối
   */
  public Transaction(
      final int type,
      final double amount,
      final double initialBalance,
      final double finalBalance) {
    this.type = type;
    this.amount = amount;
    this.initialBalance = initialBalance;
    this.finalBalance = finalBalance;
  }

  /**
   * Lấy loại giao dịch.
   *
   * @return mã loại giao dịch
   */
  public int getType() {
    return type;
  }

  /**
   * Cập nhật loại giao dịch.
   *
   * @param newType loại giao dịch mới
   */
  public void setType(final int newType) {
    this.type = newType;
  }

  /**
   * Lấy số tiền giao dịch.
   *
   * @return số tiền
   */
  public double getAmount() {
    return amount;
  }

  /**
   * Cập nhật số tiền giao dịch.
   *
   * @param newAmount số tiền mới
   */
  public void setAmount(final double newAmount) {
    this.amount = newAmount;
  }

  /**
   * Lấy số dư ban đầu.
   *
   * @return số dư ban đầu
   */
  public double getInitialBalance() {
    return initialBalance;
  }

  /**
   * Cập nhật số dư ban đầu.
   *
   * @param newInitialBalance số dư mới
   */
  public void setInitialBalance(final double newInitialBalance) {
    this.initialBalance = newInitialBalance;
  }

  /**
   * Lấy số dư sau giao dịch.
   *
   * @return số dư sau
   */
  public double getFinalBalance() {
    return finalBalance;
  }

  /**
   * Cập nhật số dư sau giao dịch.
   *
   * @param newFinalBalance số dư sau mới
   */
  public void setFinalBalance(final double newFinalBalance) {
    this.finalBalance = newFinalBalance;
  }

  /**
   * Lấy chuỗi mô tả loại giao dịch.
   *
   * @param type mã loại giao dịch
   * @return chuỗi mô tả
   */
  public static String getTypeString(final int type) {
    switch (type) {
      case TYPE_DEPOSIT_CHECKING:
        return "Nạp tiền vãng lai";
      case TYPE_WITHDRAW_CHECKING:
        return "Rút tiền vãng lai";
      case TYPE_DEPOSIT_SAVINGS:
        return "Nạp tiền tiết kiệm";
      case TYPE_WITHDRAW_SAVINGS:
        return "Rút tiền tiết kiệm";
      default:
        return "Không rõ";
    }
  }

  /**
   * Trả về tóm tắt giao dịch.
   *
   * @return chuỗi tóm tắt
   */
  public String getTransactionSummary() {
    LOGGER.info("Summary process started for type: {}", this.type);

    String typeStr = getTypeString(type);
    String initialStr = String.format(Locale.US, "%.2f", initialBalance);
    String amountStr = String.format(Locale.US, "%.2f", amount);
    String finalStr = String.format(Locale.US, "%.2f", finalBalance);

    return "- Kiểu giao dịch: "
        + typeStr
        + ". Số dư ban đầu: $"
        + initialStr
        + ". Số tiền: $"
        + amountStr
        + ". Số dư cuối: $"
        + finalStr
        + ".";
  }
}
