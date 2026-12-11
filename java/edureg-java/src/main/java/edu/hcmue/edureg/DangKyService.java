package edu.hcmue.edureg;

public class DangKyService {
    public static final int TIN_CHI_TOI_DA = 25;

    private final HocPhanRepository repo;

    public DangKyService(HocPhanRepository repo) {
        this.repo = repo;
    }

    public boolean coTheDangKy(String maSV, int tinChiMoi) {
        int daDangKy = repo.tongTinChiDaDangKy(maSV);
        return daDangKy + tinChiMoi <= TIN_CHI_TOI_DA;
    }
}
