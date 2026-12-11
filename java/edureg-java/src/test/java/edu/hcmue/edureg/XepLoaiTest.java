package edu.hcmue.edureg;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Kiểm thử đơn vị cho XepLoai")
class XepLoaiTest {

    @ParameterizedTest(name = "[{index}] Điểm {0} -> {1}")
    @CsvFileSource(resources = "/diem-bva.csv", numLinesToSkip = 1)
    void quyDoiTaiCacBien(double diem, String mongDoi) {
        assertEquals(mongDoi, XepLoai.quyDoi(diem));
    }

    @ParameterizedTest(name = "Điểm không hợp lệ: {0}")
    @ValueSource(doubles = { -0.1, 10.1, 12.0, Double.NaN })
    void diemKhongHopLe(double diem) {
        assertThrows(IllegalArgumentException.class, () -> XepLoai.quyDoi(diem));
    }
}
