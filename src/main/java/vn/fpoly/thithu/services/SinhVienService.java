package vn.fpoly.thithu.services;


import vn.fpoly.thithu.model.SinhVien;

import java.util.ArrayList;
import java.util.List;


public class SinhVienService {
    private List<SinhVien> danhSachSV = new ArrayList<>();

    // Hàm phụ để kiểm tra (Validate) dữ liệu trống
    private void validateSinhVien(SinhVien sv) {
        if (sv == null) {
            throw new IllegalArgumentException("Sinh viên không được null");
        }
        if (sv.getMaSV() == null || sv.getMaSV().trim().isEmpty()) {
            throw new IllegalArgumentException("Mã SV không được để trống");
        }
        if (sv.getTen() == null || sv.getTen().trim().isEmpty()) {
            throw new IllegalArgumentException("Tên không được để trống");
        }
        if (sv.getChuyenNganh() == null || sv.getChuyenNganh().trim().isEmpty()) {
            throw new IllegalArgumentException("Chuyên ngành không được để trống");
        }
    }

    // 1. Hàm Thêm Sinh Viên
    public void themSinhVien(SinhVien sv) {
        validateSinhVien(sv); // Gọi validate trước khi thêm
        danhSachSV.add(sv);
    }

    // 2. Hàm Sửa Sinh Viên (Dựa vào Mã SV để tìm và sửa)
    public void suaSinhVien(SinhVien svMoi, String maSVCanSua) {
        validateSinhVien(svMoi); // Validate dữ liệu mới

        boolean timThay = false;
        for (int i = 0; i < danhSachSV.size(); i++) {
            if (danhSachSV.get(i).getMaSV().equals(maSVCanSua)) {
                danhSachSV.set(i, svMoi); // Cập nhật
                timThay = true;
                break;
            }
        }

        if (!timThay) {
            throw new IllegalArgumentException("Không tìm thấy sinh viên với mã: " + maSVCanSua);
        }
    }

    // Hàm hỗ trợ để Test
    public List<SinhVien> getDanhSachSV() {
        return danhSachSV;
    }
}
