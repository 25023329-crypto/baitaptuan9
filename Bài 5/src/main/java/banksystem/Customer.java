package banksystem;

import java.util.ArrayList;
import java.util.List;

/**
 * Lớp Customer đại diện cho một khách hàng.
 */
public final class Customer {
  private long idNumber;
  private String fullName;
  private List<Account> accountList;

  /**
   * Constructor không tham số.
   */
  public Customer() {
    this(0L, "");
  }

  /**
   * Khởi tạo khách hàng.
   *
   * @param idNumber số CMND/CCCD
   * @param fullName họ tên
   */
  public Customer(final long idNumber, final String fullName) {
    this.idNumber = idNumber;
    this.fullName = fullName;
    this.accountList = new ArrayList<>();
  }

  /**
   * Lấy số CMND/CCCD.
   *
   * @return số CMND
   */
  public long getIdNumber() {
    return idNumber;
  }

  /**
   * Cập nhật số CMND/CCCD.
   *
   * @param newIdNumber số CMND mới
   */
  public void setIdNumber(final long newIdNumber) {
    this.idNumber = newIdNumber;
  }

  /**
   * Lấy họ tên.
   *
   * @return họ tên
   */
  public String getFullName() {
    return fullName;
  }

  /**
   * Cập nhật họ tên.
   *
   * @param newFullName họ tên mới
   */
  public void setFullName(final String newFullName) {
    this.fullName = newFullName;
  }

  /**
   * Lấy danh sách tài khoản.
   *
   * @return danh sách tài khoản
   */
  public List<Account> getAccountList() {
    return accountList;
  }

  /**
   * Cập nhật danh sách tài khoản.
   *
   * @param newAccountList danh sách mới
   */
  public void setAccountList(final List<Account> newAccountList) {
    if (newAccountList == null) {
      this.accountList = new ArrayList<>();
    } else {
      this.accountList = newAccountList;
    }
  }

  /**
   * Thêm tài khoản cho khách hàng.
   *
   * @param account tài khoản cần thêm
   */
  public void addAccount(final Account account) {
    if (account == null) {
      return;
    }
    if (!accountList.contains(account)) {
      accountList.add(account);
    }
  }

  /**
   * Xóa tài khoản khỏi khách hàng.
   *
   * @param account tài khoản cần xóa
   */
  public void removeAccount(final Account account) {
    if (account == null) {
      return;
    }
    accountList.remove(account);
  }

  /**
   * Lấy thông tin khách hàng.
   *
   * @return chuỗi thông tin
   */
  public String getCustomerInfo() {
    return "Số CMND: " + idNumber + ". Họ tên: " + fullName + ".";
  }
}
