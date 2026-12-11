package edu.hcmue.edureg;

public final class HocLuc {
    private HocLuc() {
    }

    public static String xepLoaiHocLuc(double diemTB4) {
        if (Double.isNaN(diemTB4) || diemTB4 < 0.0 || diemTB4 > 4.0) {
            return "Không hợp lệ";
        }
        if (diemTB4 >= 3.6) {
            return "Xuất sắc";
        }
        if (diemTB4 >= 3.2) {
            return "Giỏi";
        }
        if (diemTB4 >= 2.5) {
            return "Khá";
        }
        if (diemTB4 >= 2.0) {
            return "Trung bình";
        }
        return "Yếu";
    }
}
