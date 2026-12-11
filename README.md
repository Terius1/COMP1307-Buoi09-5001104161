# COMP1307 – Buổi 9: Kiểm thử tự động (JUnit 5 & NUnit 4)

- **Sinh viên:** Đặng Trung Tín
- **MSSV:** 50.01.104.161
- **Lớp:** COMP130702
- **Nhóm:** 3

## Cấu trúc dự án

- `java/edureg-java`: Dự án Java Maven dùng JUnit 5, Mockito và JaCoCo (`XepLoai`, `DangKyService`, `HocLuc`, `HocPhi`).
- `dotnet`: Giải pháp .NET dùng NUnit 4 và Coverlet (`HocPhi`, `DiemTB`, `HocPhiCsvTests` đọc 20 bộ dữ liệu từ `hoc-phi.csv`).
- `.github/workflows/ci.yml`: Workflow GitHub Actions chạy tự động `mvn -B test` (JDK 17) và `dotnet test` (.NET 8) trên mỗi `push` / `pull_request`.
