package banksystem;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Lớp đại diện cho Ngân hàng quản lý danh sách khách hàng.
 */
public final class Bank {
  /** Logger cho Bank. */
  private static final Logger LOGGER = LoggerFactory.getLogger(Bank.class);
  /** Biểu thức chính quy cho ID. */
  private static final String ID_PATTERN = "\\d{9}";
  /** Số lượng phần tử tối thiểu trên một dòng thông tin tài khoản. */
  private static final int MIN_PARTS = 3;

  private List<Customer> customerList;

  /**
   * Khởi tạo ngân hàng.
   */
  public Bank() {
    this.customerList = new ArrayList<>();
  }

  /**
   * Lấy danh sách khách hàng.
   *
   * @return danh sách khách hàng
   */
  public List<Customer> getCustomerList() {
    return customerList;
  }

  /**
   * Cập nhật danh sách khách hàng.
   *
   * @param newCustomerList danh sách mới
   */
  public void setCustomerList(final List<Customer> newCustomerList) {
    if (newCustomerList == null) {
      this.customerList = new ArrayList<>();
    } else {
      this.customerList = newCustomerList;
    }
  }

  /**
   * Đọc danh sách khách hàng từ luồng đầu vào.
   *
   * @param inputStream luồng dữ liệu đầu vào
   */
  public void readCustomerList(final InputStream inputStream) {
    LOGGER.info("Bắt đầu đọc dữ liệu khách hàng...");
    if (inputStream == null) {
      return;
    }

    try (BufferedReader reader =
        new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
      String line;
      Customer currentCustomer = null;

      while ((line = reader.readLine()) != null) {
        line = line.trim();
        if (line.isEmpty()) {
          continue;
        }

        int lastSpaceIndex = line.lastIndexOf(' ');
        if (lastSpaceIndex > 0) {
          String token = line.substring(lastSpaceIndex + 1).trim();
          if (token.matches(ID_PATTERN)) {
            String name = line.substring(0, lastSpaceIndex).trim();
            currentCustomer = new Customer(Long.parseLong(token), name);
            this.customerList.add(currentCustomer);
            LOGGER.debug("Thêm khách hàng: {}", name);
          } else if (currentCustomer != null) {
            parseAccountLine(line, currentCustomer);
          }
        }
      }
    } catch (Exception e) {
      LOGGER.error("Lỗi khi đọc dữ liệu: {}", e.getMessage(), e);
    }
  }

  private void parseAccountLine(final String line, final Customer customer) {
    String[] parts = line.split("\\s+");
    if (parts.length >= MIN_PARTS) {
      try {
        long accountNumber = Long.parseLong(parts[0]);
        double balance = Double.parseDouble(parts[2]);
        String type = parts[1];

        if (Account.CHECKING_TYPE.equals(type)) {
          customer.addAccount(new CheckingAccount(accountNumber, balance));
        } else if (Account.SAVINGS_TYPE.equals(type)) {
          customer.addAccount(new SavingsAccount(accountNumber, balance));
        }
      } catch (NumberFormatException e) {
        LOGGER.warn("Lỗi định dạng số khi parse account: {}", line, e);
      }
    }
  }

  /**
   * Lấy thông tin khách hàng sắp xếp theo ID.
   *
   * @return chuỗi thông tin khách hàng
   */
  public String getCustomersInfoByIdOrder() {
    List<Customer> copy = new ArrayList<>(customerList);
    copy.sort(Comparator.comparingLong(Customer::getIdNumber));

    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < copy.size(); i++) {
      sb.append(copy.get(i).getCustomerInfo());
      if (i < copy.size() - 1) {
        sb.append("\n");
      }
    }
    return sb.toString();
  }

  /**
   * Lấy thông tin khách hàng sắp xếp theo tên.
   *
   * @return chuỗi thông tin khách hàng
   */
  public String getCustomersInfoByNameOrder() {
    List<Customer> copy = new ArrayList<>(customerList);
    copy.sort((c1, c2) -> {
      int nameCompare = c1.getFullName().compareTo(c2.getFullName());
      if (nameCompare != 0) {
        return nameCompare;
      }
      return Long.compare(c1.getIdNumber(), c2.getIdNumber());
    });

    StringBuilder sb = new StringBuilder();
    for (Customer c : copy) {
      sb.append(c.getCustomerInfo()).append("\n");
    }
    return sb.toString().trim();
  }
}