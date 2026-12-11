package edu.hcmue.edureg;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("Kiểm thử DangKyService với Mockito")
class DangKyServiceTest {

    @Mock
    private HocPhanRepository repo;

    @InjectMocks
    private DangKyService service;

    @Test
    void choPhepDangKyKhiDuoiGioiHan() {
        when(repo.tongTinChiDaDangKy("SV01")).thenReturn(15);
        assertTrue(service.coTheDangKy("SV01", 3));
        verify(repo).tongTinChiDaDangKy("SV01");
    }

    @Test
    void kiemTraBien25TinChi() {
        when(repo.tongTinChiDaDangKy("SV02")).thenReturn(22);
        assertTrue(service.coTheDangKy("SV02", 3));
        verify(repo).tongTinChiDaDangKy("SV02");
    }

    @Test
    void tuChoiKhiVuotQua25TinChi() {
        when(repo.tongTinChiDaDangKy("SV03")).thenReturn(23);
        assertFalse(service.coTheDangKy("SV03", 3));
        verify(repo).tongTinChiDaDangKy("SV03");
    }

    @Test
    void choPhepKhiChuaDangKyTinChiNao() {
        when(repo.tongTinChiDaDangKy("SV04")).thenReturn(0);
        assertTrue(service.coTheDangKy("SV04", 4));
        verify(repo).tongTinChiDaDangKy("SV04");
    }
}
