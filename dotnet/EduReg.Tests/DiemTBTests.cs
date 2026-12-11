using System;
using EduReg.Core;
using NUnit.Framework;

namespace EduReg.Tests;

[TestFixture]
public class DiemTBTests
{
    private const double Tol = 1e-9;

    [Test]
    public void TinhDiemTB_MangRong_TraVeKhong()
    {
        // Arrange (vòng lặp 0 lần)
        double[] diem = Array.Empty<double>();
        int[] tinChi = Array.Empty<int>();

        // Act
        double thucTe = DiemTB.TinhDiemTB(diem, tinChi);

        // Assert
        Assert.That(thucTe, Is.EqualTo(0.0).Within(Tol));
    }

    [Test]
    public void TinhDiemTB_MotPhanTu_TraVeChinhDiemDo()
    {
        // Arrange (vòng lặp 1 lần)
        double[] diem = { 8.5 };
        int[] tinChi = { 3 };

        // Act
        double thucTe = DiemTB.TinhDiemTB(diem, tinChi);

        // Assert
        Assert.That(thucTe, Is.EqualTo(8.5).Within(Tol));
    }

    [Test]
    public void TinhDiemTB_HaiPhanTu_TinhDungTrongSo()
    {
        // Arrange (vòng lặp 2 lần): (8.0*3 + 6.0*2) / (3 + 2) = 36 / 5 = 7.20
        double[] diem = { 8.0, 6.0 };
        int[] tinChi = { 3, 2 };

        // Act
        double thucTe = DiemTB.TinhDiemTB(diem, tinChi);

        // Assert
        Assert.That(thucTe, Is.EqualTo(7.2).Within(Tol));
    }

    [Test]
    public void TinhDiemTB_NhieuPhanTu_LamTronHaiChuSo()
    {
        // Arrange (vòng lặp nhiều lần – 4 phần tử):
        // (8.5*3 + 7.0*4 + 9.0*2 + 6.5*3) / (3 + 4 + 2 + 3) = 91 / 12 = 7.5833... -> 7.58
        double[] diem = { 8.5, 7.0, 9.0, 6.5 };
        int[] tinChi = { 3, 4, 2, 3 };

        // Act
        double thucTe = DiemTB.TinhDiemTB(diem, tinChi);

        // Assert
        Assert.That(thucTe, Is.EqualTo(7.58).Within(Tol));
    }

    [Test]
    public void TinhDiemTB_TongTinChiBangKhong_TraVeKhong()
    {
        // Arrange
        double[] diem = { 8.0, 7.0 };
        int[] tinChi = { 0, 0 };

        // Act
        double thucTe = DiemTB.TinhDiemTB(diem, tinChi);

        // Assert
        Assert.That(thucTe, Is.EqualTo(0.0).Within(Tol));
    }

    [Test]
    public void TinhDiemTB_HaiMangKhacDoDai_NemArgumentException()
    {
        // Arrange
        double[] diem = { 8.0, 7.5, 9.0 };
        int[] tinChi = { 3, 2 };

        // Act & Assert
        Assert.Throws<ArgumentException>(() => DiemTB.TinhDiemTB(diem, tinChi));
    }

    [Test]
    public void TinhDiemTB_MangNull_NemArgumentException()
    {
        // Arrange
        double[]? diem = null;
        int[] tinChi = { 3 };

        // Act & Assert
        Assert.Throws<ArgumentException>(() => DiemTB.TinhDiemTB(diem!, tinChi));
    }
}
