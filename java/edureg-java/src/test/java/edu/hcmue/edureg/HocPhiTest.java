package edu.hcmue.edureg;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Kiểm thử HocPhi (Java)")
class HocPhiTest {

    @Test
    void tinhHocPhiLyThuyetDienN() {
        assertEquals(1_500_000L, HocPhi.tinhHocPhi(3, false, 'N'));
    }

    @Test
    void tinhHocPhiThucHanhDienA() {
        assertEquals(0L, HocPhi.tinhHocPhi(3, true, 'A'));
    }

    @Test
    void tinhHocPhiLyThuyetDienB() {
        assertEquals(750_000L, HocPhi.tinhHocPhi(3, false, 'B'));
    }

    @Test
    void tinhHocPhiThucHanhDienC() {
        assertEquals(1_260_000L, HocPhi.tinhHocPhi(3, true, 'C'));
    }

    @Test
    void nemNgoaiLeKhiDuLieuKhongHopLe() {
        assertThrows(IllegalArgumentException.class, () -> HocPhi.tinhHocPhi(0, false, 'N'));
        assertThrows(IllegalArgumentException.class, () -> HocPhi.tinhHocPhi(3, false, 'X'));
    }
}
