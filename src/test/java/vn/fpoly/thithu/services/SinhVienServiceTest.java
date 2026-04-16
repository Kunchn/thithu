package vn.fpoly.thithu.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import vn.fpoly.thithu.model.SinhVien;

class SinhVienServiceTest {
    private SinhVienService service;
    @BeforeEach
    void setUp() {
        // Khởi tạo lại service mới tinh trước mỗi lần test để tránh rác dữ liệu
        service = new SinhVienService();
    }
    // ============ TEST HÀM THÊM ============

    @Test
    void testThemSinhVien_ThanhCong() {
        SinhVien sv = new SinhVien("PH123", "Nguyen Van A", 20, 8.5f, 3, "CNTT");
        service.themSinhVien(sv);

        // Kiểm tra xem danh sách đã có 1 người chưa
        Assertions.assertEquals(1, service.getDanhSachSV().size());
        // Kiểm tra xem người đầu tiên có đúng tên không
        Assertions.assertEquals("Nguyen Van A", service.getDanhSachSV().get(0).getTen());
    }

    @Test
    void testThemSinhVien_MaSVTrong_NemRaLoi() {
        // Cố tình tạo sinh viên có mã rỗng ""
        SinhVien sv = new SinhVien("", "Nguyen Van A", 20, 8.5f, 3, "CNTT");

        // Dùng assertThrows để mong đợi hệ thống sẽ chửi lỗi IllegalArgumentException
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            service.themSinhVien(sv);
        });

        Assertions.assertEquals("Mã SV không được để trống", exception.getMessage());
    }

    // ============ TEST HÀM SỬA ============

    @Test
    void testSuaSinhVien_ThanhCong() {
        // 1. Thêm 1 sinh viên vào trước
        SinhVien svCu = new SinhVien("PH123", "Nguyen Van A", 20, 8.5f, 3, "CNTT");
        service.themSinhVien(svCu);

        // 2. Tạo thông tin sinh viên mới
        SinhVien svMoi = new SinhVien("PH123", "Tran Van B", 21, 9.0f, 4, "UDPM");

        // 3. Thực hiện sửa
        service.suaSinhVien(svMoi, "PH123");

        // 4. Kiểm tra xem tên đã được đổi thành "Tran Van B" chưa
        Assertions.assertEquals("Tran Van B", service.getDanhSachSV().get(0).getTen());
        Assertions.assertEquals(9.0f, service.getDanhSachSV().get(0).getDiemTrungBinh());
    }

    @Test
    void testSuaSinhVien_KhongTimThayMa_NemRaLoi() {
        // Thêm mã PH123 nhưng lại đi sửa PH999
        SinhVien svCu = new SinhVien("PH123", "A", 20, 8.5f, 3, "CNTT");
        service.themSinhVien(svCu);

        SinhVien svMoi = new SinhVien("PH123", "B", 20, 8.5f, 3, "CNTT");

        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            service.suaSinhVien(svMoi, "PH999"); // Mã không tồn tại
        });

        Assertions.assertEquals("Không tìm thấy sinh viên với mã: PH999", exception.getMessage());
    }
}