using System;

namespace EduReg.Core;

public static class HocPhi
{
    private const decimal DonGiaLyThuyet = 500_000m;
    private const decimal DonGiaThucHanh = 600_000m;

    public static decimal TinhHocPhi(int soTinChi, bool thucHanh, char dien)
    {
        if (soTinChi <= 0)
            throw new ArgumentOutOfRangeException(nameof(soTinChi), "Số tín chỉ phải lớn hơn 0.");

        decimal donGia = thucHanh ? DonGiaThucHanh : DonGiaLyThuyet;
        decimal hocPhiGoc = soTinChi * donGia;

        return dien switch
        {
            'A' => 0m,
            'B' => hocPhiGoc * 0.5m,
            'C' => hocPhiGoc * 0.7m,
            'N' => hocPhiGoc,
            _ => throw new ArgumentException($"Diện miễn giảm không hợp lệ: {dien}", nameof(dien))
        };
    }
}
