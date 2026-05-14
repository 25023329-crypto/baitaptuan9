package banksystem;

import org.junit.jupiter.api.Test;
import java.io.File;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FilePathTest {

    @Test
    public void testFilePathHandling() {
        // Cố tình sử dụng định dạng đường dẫn cứng của Windows
        String directory = "reports";
        String filename = "daily_report.txt";
        
        // Sử dụng dấu gạch chéo ngược kép (\\) chỉ hoạt động đúng trên Windows
        File file = new File(directory + "\\" + filename);
        
        // Kiểm tra xem thư mục cha có đúng là "reports" không
        // Test này sẽ PASS trên Windows, nhưng FAIL trên Linux/macOS
        // vì trên Linux/macOS, toàn bộ "reports\daily_report.txt" được coi là tên file
        // và thư mục cha sẽ là null.
        assertEquals(directory, file.getParent(), 
            "Thư mục cha phải là '" + directory + "'. Nếu lỗi, hệ điều hành không hiểu dấu '\\'");
    }
}
