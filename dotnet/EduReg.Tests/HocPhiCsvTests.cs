using System.Collections.Generic;
using System.Globalization;
using System.IO;
using System.Linq;
using EduReg.Core;
using NUnit.Framework;

namespace EduReg.Tests;

[TestFixture]
public class HocPhiCsvTests
{
    public static IEnumerable<TestCaseData> DuLieuTuCsv()
    {
        string path = Path.Combine(TestContext.CurrentContext.TestDirectory, "hoc-phi.csv");
        foreach (string line in File.ReadLines(path).Skip(1))
        {
            if (string.IsNullOrWhiteSpace(line)) continue;
            string[] parts = line.Split(',');
            int soTinChi = int.Parse(parts[0], CultureInfo.InvariantCulture);
            bool thucHanh = bool.Parse(parts[1]);
            char dien = parts[2].Trim()[0];
            decimal mongDoi = decimal.Parse(parts[3], CultureInfo.InvariantCulture);

            yield return new TestCaseData(soTinChi, thucHanh, dien, mongDoi)
                .SetName($"CSV_TC{soTinChi}_TH{thucHanh}_Dien{dien}_Expect{mongDoi}");
        }
    }

    [TestCaseSource(nameof(DuLieuTuCsv))]
    public void TinhHocPhi_TuTepCsv_TraVeDungSoTien(int soTinChi, bool thucHanh, char dien, decimal mongDoi)
    {
        // Act
        decimal thucTe = HocPhi.TinhHocPhi(soTinChi, thucHanh, dien);

        // Assert
        Assert.That(thucTe, Is.EqualTo(mongDoi));
    }
}
