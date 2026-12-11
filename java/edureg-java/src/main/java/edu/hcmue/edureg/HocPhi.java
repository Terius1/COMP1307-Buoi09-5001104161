package edu.hcmue.edureg;

public final class HocPhi {
    private static final long DON_GIA_LY_THUYET = 500_000L;
    private static final long DON_GIA_THUC_HANH = 600_000L;

    private HocPhi() {
    }

    public static long tinhHocPhi(int soTinChi, boolean thucHanh, char dien) {
        if (soTinChi <= 0) {
            throw new IllegalArgumentException("Số tín chỉ phải > 0");
        }
        long goc = soTinChi * (thucHanh ? DON_GIA_THUC_HANH : DON_GIA_LY_THUYET);
        return switch (dien) {
            case 'A' -> 0L;
            case 'B' -> Math.round(goc * 0.5);
            case 'C' -> Math.round(goc * 0.7);
            case 'N' -> goc;
            default -> throw new IllegalArgumentException("Diện không hợp lệ: " + dien);
        };
    }
}
