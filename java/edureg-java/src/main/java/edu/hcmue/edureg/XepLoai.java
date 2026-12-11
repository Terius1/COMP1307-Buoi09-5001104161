package edu.hcmue.edureg;

public final class XepLoai {
    private XepLoai() {
    }

    public static String quyDoi(double diem) {
        if (Double.isNaN(diem) || diem < 0.0 || diem > 10.0) {
            throw new IllegalArgumentException("Điểm không hợp lệ: " + diem);
        }
        if (diem >= 8.5) {
            return "A";
        }
        if (diem >= 7.0) {
            return "B";
        }
        if (diem >= 5.5) {
            return "C";
        }
        if (diem >= 4.0) {
            return "D";
        }
        return "F";
    }
}
