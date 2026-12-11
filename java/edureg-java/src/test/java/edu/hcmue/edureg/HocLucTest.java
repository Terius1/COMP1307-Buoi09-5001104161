package edu.hcmue.edureg;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Bài 9.3 – Kiểm thử BVA bằng @CsvSource cho HocLuc.xepLoaiHocLuc()")
class HocLucTest {

    @ParameterizedTest(name = "[{index}] BVA diemTB4 = {0} → {1}")
    @CsvSource({
            // Ngoài biên dưới (biên 0)
            "-1.0, Không hợp lệ",
            "-0.1, Không hợp lệ",
            // Biên 0 và biên 2.0 (Yếu ↔ Trung bình)
            " 0.0, Yếu",
            " 1.9, Yếu",
            " 2.0, Trung bình",
            // Biên 2.5 (Trung bình ↔ Khá)
            " 2.4, Trung bình",
            " 2.5, Khá",
            // Biên 3.2 (Khá ↔ Giỏi)
            " 3.1, Khá",
            " 3.2, Giỏi",
            // Biên 3.6 (Giỏi ↔ Xuất sắc)
            " 3.5, Giỏi",
            " 3.6, Xuất sắc",
            // Biên 4.0 và ngoài biên trên
            " 4.0, Xuất sắc",
            " 4.1, Không hợp lệ",
            " 5.0, Không hợp lệ"
    })
    void kiemTraGiaTriBienVaKhongHopLe(double diemTB4, String mongDoi) {
        // Arrange: tham số diemTB4 và mongDoi truyền từ @CsvSource

        // Act
        String thucTe = HocLuc.xepLoaiHocLuc(diemTB4);

        // Assert
        assertEquals(mongDoi, thucTe);
    }

    @Test
    @DisplayName("Giá trị đại diện nằm giữa miền hợp lệ (EP)")
    void giaTriDaiDienGiuaMien() {
        // Arrange
        double diemTB4 = 3.0;

        // Act
        String thucTe = HocLuc.xepLoaiHocLuc(diemTB4);

        // Assert
        assertEquals("Khá", thucTe);
    }
}
