using System;
using EduReg.Core;
using NUnit.Framework;

namespace EduReg.Tests;

[TestFixture]
public class HocPhiTests
{
    [Test]
    public void HP01_LyThuyet_DienN()
    {
        Assert.That(HocPhi.TinhHocPhi(3, false, 'N'), Is.EqualTo(1_500_000m));
    }

    [Test]
    public void HP02_ThucHanh_DienN()
    {
        Assert.That(HocPhi.TinhHocPhi(3, true, 'N'), Is.EqualTo(1_800_000m));
    }

    [Test]
    public void HP03_DienA_Mien100PhanTram()
    {
        Assert.That(HocPhi.TinhHocPhi(3, false, 'A'), Is.EqualTo(0m));
    }

    [Test]
    public void HP04_DienB_Giam50PhanTram()
    {
        Assert.That(HocPhi.TinhHocPhi(3, false, 'B'), Is.EqualTo(750_000m));
    }

    [Test]
    public void HP05_DienC_Giam30PhanTram()
    {
        Assert.That(HocPhi.TinhHocPhi(3, false, 'C'), Is.EqualTo(1_050_000m));
    }

    [Test]
    public void HP06_Bien1TinChi_LyThuyet()
    {
        Assert.That(HocPhi.TinhHocPhi(1, false, 'N'), Is.EqualTo(500_000m));
    }

    [Test]
    public void HP07_ThucHanh_DienB()
    {
        Assert.That(HocPhi.TinhHocPhi(2, true, 'B'), Is.EqualTo(600_000m));
    }

    [Test]
    public void HP08_SoTinChiBangKhong_NemNgoaiLe()
    {
        Assert.Throws<ArgumentOutOfRangeException>(() => HocPhi.TinhHocPhi(0, false, 'N'));
    }

    [Test]
    public void HP09_SoTinChiAm_NemNgoaiLe()
    {
        Assert.Throws<ArgumentOutOfRangeException>(() => HocPhi.TinhHocPhi(-2, false, 'N'));
    }

    [Test]
    public void HP10_DienKhongHopLe_NemNgoaiLe()
    {
        Assert.Throws<ArgumentException>(() => HocPhi.TinhHocPhi(3, false, 'X'));
    }
}
