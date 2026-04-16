package vn.fpoly.thithu;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumTest {
    private WebDriver webDriver;

    // Thiết lập WebDriver trước khi chạy test
    @BeforeEach
    void setup() {
        // Tự động tải và cài đặt ChromeDriver tương thích với trình duyệt Chrome trên máy bạn
        WebDriverManager.chromedriver().setup();
        webDriver = new ChromeDriver();
    }

    @Test
    void testDangNhap() throws InterruptedException {
        // 1. Mở trang web (0.5 Điểm)
        webDriver.get("https://anupdamoda.github.io/AceOnlineShoePortal/index.html");

        // 2. Click vào menu (3 gạch ngang) để đến Sign In Portal (1 Điểm)
        webDriver.findElement(By.xpath("//*[@id=\"menuToggle\"]/input")).click();

        // Tạm dừng 2 giây để đợi hiệu ứng menu mở ra (Tránh lỗi chưa kịp mở đã click)
        Thread.sleep(2000);

        // Click vào chữ "Sign In Portal" trong menu
        webDriver.findElement(By.xpath("//*[@id=\"menu\"]/a[2]/li")).click();
        Thread.sleep(2000); // Đợi chuyển sang trang đăng nhập

        // Điền username và password
        webDriver.findElement(By.xpath("//*[@id=\"usr\"]")).sendKeys("sa");
        webDriver.findElement(By.xpath("//*[@id=\"pwd\"]")).sendKeys("sa");

        // Click nút Login
        webDriver.findElement(By.xpath("//*[@id=\"second_form\"]/input")).click();

        // Dừng 2 giây để giám thị (hoặc bạn) nhìn thấy đã đăng nhập thành công
        Thread.sleep(2000);
    }

    // Dọn dẹp sau khi chạy xong
    @AfterEach
    void tearDown() {
        // 3. Đóng trang web (0.5 Điểm)
        if (webDriver != null) {
            webDriver.quit(); // Lệnh quit() sẽ đóng hoàn toàn trình duyệt
        }
    }
}
