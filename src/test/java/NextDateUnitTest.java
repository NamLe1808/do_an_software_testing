/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */


import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import src.do_an_sw.NextDate;

public class NextDateUnitTest {

    // =========================================================================
    // I. PHÂN VÙNG TƯƠNG ĐƯƠNG (EQUIVALENCE PARTITIONING - ECP) (10 Tests)
    // =========================================================================
    
    @Test
    void test01_ECP_Valid_NormalDate() {
        // Vùng hợp lệ: Ngày giữa tháng, năm thường
        assertEquals("16/6/2000", NextDate.getNextDate(15, 6, 2000));
    }

    @Test
    void test02_ECP_Valid_EndOfMonth30() {
        // Vùng hợp lệ: Cuối tháng 30 ngày
        assertEquals("1/5/2025", NextDate.getNextDate(30, 4, 2025));
    }

    @Test
    void test03_ECP_Valid_EndOfMonth31() {
        // Vùng hợp lệ: Cuối tháng 31 ngày (không phải tháng 12)
        assertEquals("1/2/2025", NextDate.getNextDate(31, 1, 2025));
    }

    @Test
    void test04_ECP_Valid_EndOfYear() {
        // Vùng hợp lệ: Cuối năm
        assertEquals("1/1/2026", NextDate.getNextDate(31, 12, 2025));
    }

    @Test
    void test05_ECP_Invalid_YearTooLow() {
        // Vùng không hợp lệ: Năm < 1582
        assertEquals("Year out of valid range (1582 - 3000).", NextDate.getNextDate(1, 9, 1500));
    }

    @Test
    void test06_ECP_Invalid_YearTooHigh() {
        // Vùng không hợp lệ: Năm > 3000
        assertEquals("Year out of valid range (1582 - 3000).", NextDate.getNextDate(1, 11, 3001));
    }

    @Test
    void test07_ECP_Invalid_MonthTooLow() {
        // Vùng không hợp lệ: Tháng < 1
        assertEquals("Invalid Month (1 - 12).", NextDate.getNextDate(1, 0, 2025));
    }

    @Test
    void test08_ECP_Invalid_MonthTooHigh() {
        // Vùng không hợp lệ: Tháng > 12
        assertEquals("Invalid Month (1 - 12).", NextDate.getNextDate(1, 13, 2025));
    }

    @Test
    void test09_ECP_Invalid_DayTooLow() {
        // Vùng không hợp lệ: Ngày < 1
        assertEquals("Invalid Day (1 - 31).", NextDate.getNextDate(0, 1, 2025));
    }

    @Test
    void test10_ECP_Invalid_DayTooHighGeneric() {
        // Vùng không hợp lệ: Ngày > 31 (chung cho check if (day > 31))
        assertEquals("Invalid Day (1 - 31).", NextDate.getNextDate(32, 1, 2025));
    }

    // =========================================================================
    // II. PHÂN TÍCH GIÁ TRỊ BIÊN (BOUNDARY VALUE ANALYSIS - BVA) (15 Tests)
    // =========================================================================
    
    @Test
    void test11_BVA_MinYear() {
        // Biên dưới năm: 1582
        assertEquals("2/1/1582", NextDate.getNextDate(1, 1, 1582));
    }

    @Test
    void test12_BVA_MinYear_Minus1() {
        // Dưới biên năm: 1581
        assertEquals("Year out of valid range (1582 - 3000).", NextDate.getNextDate(31, 12, 1580));
    }

    @Test
    void test13_BVA_MaxYear_BoundaryLimit() {
        // Biên trên năm: 3000 (Xử lý ngày cuối cùng của năm max)
        // Code logic: if (year < 3000) nextYear = year + 1 else return Error
        assertEquals("Cannot calculate next date (Year limit 3000 reached).", NextDate.getNextDate(31, 12, 3000));
    }

    @Test
    void test14_BVA_MaxYear_NormalDay() {
        // Năm 3000 nhưng chưa phải ngày cuối năm (vẫn tính được)
        assertEquals("31/12/3000", NextDate.getNextDate(30, 12, 3000));
    }

    @Test
    void test15_BVA_MaxYear_Plus1() {
        // Trên biên năm: 3001
        assertEquals("Year out of valid range (1582 - 3000).", NextDate.getNextDate(1, 1, 3001));
    }

    @Test
    void test16_BVA_Month_Min() {
        // Biên tháng: 1
        assertEquals("2/1/2025", NextDate.getNextDate(1, 1, 2025));
    }

    @Test
    void test17_BVA_Month_Max() {
        // Biên tháng: 12
        assertEquals("2/12/2025", NextDate.getNextDate(1, 12, 2025));
    }

    @Test
    void test18_BVA_Day_Min() {
        // Biên ngày: 1
        assertEquals("2/1/2025", NextDate.getNextDate(1, 1, 2025));
    }

    @Test
    void test19_BVA_Month30_Boundary() {
        // Biên ngày của tháng 30 ngày: 30
        assertEquals("1/10/2025", NextDate.getNextDate(30, 9, 2025));
    }

    @Test
    void test20_BVA_Month30_Exceed() {
        // Vượt biên tháng 30 ngày: 31/4 -> Lỗi logic ngày trong tháng
        assertEquals("Invalid date 4/2025 (Max 30 day).", NextDate.getNextDate(31, 4, 2025));
    }

    @Test
    void test21_BVA_Feb_NonLeap_Boundary() {
        // Biên tháng 2 năm không nhuận: 28
        assertEquals("1/3/2025", NextDate.getNextDate(28, 2, 2025));
    }

    @Test
    void test22_BVA_Feb_NonLeap_Exceed() {
        // Vượt biên tháng 2 năm không nhuận: 29
        assertEquals("Invalid date 2/2025 (Max 28 day).", NextDate.getNextDate(29, 2, 2025));
    }

    @Test
    void test23_BVA_Feb_Leap_Boundary() {
        // Biên tháng 2 năm nhuận: 29
        assertEquals("1/3/2024", NextDate.getNextDate(29, 2, 2024));
    }

    @Test
    void test24_BVA_Feb_Leap_Exceed() {
        // Vượt biên tháng 2 nhuận: 30
        assertEquals("Invalid date 2/2024 (Max 29 day).", NextDate.getNextDate(30, 2, 2024));
    }

    @Test
    void test25_BVA_JustBeforeEndOfMonth() {
        // Gần biên: Ngày 29 của tháng 30 ngày
        assertEquals("30/11/2025", NextDate.getNextDate(29, 11, 2025));
    }

    // =========================================================================
    // III. BẢNG QUYẾT ĐỊNH (DECISION TABLE) (15 Tests)
    // =========================================================================
    
    // --- Logic Năm Nhuận ---
    @Test
    void test26_DT_Leap_Div400() {
        // Rule: Chia hết 400 -> Nhuận -> Tháng 2 có 29 ngày
        assertEquals("29/2/2000", NextDate.getNextDate(28, 2, 2000));
    }

    @Test
    void test27_DT_Leap_Div4_Not100() {
        // Rule: Chia hết 4, không chia hết 100 -> Nhuận
        assertEquals("29/2/2024", NextDate.getNextDate(28, 2, 2024));
    }

    @Test
    void test28_DT_NonLeap_Div100_Not400() {
        // Rule: Chia hết 100, không chia hết 400 -> Không nhuận -> T2 có 28 ngày
        assertEquals("1/3/1900", NextDate.getNextDate(28, 2, 1900));
    }

    @Test
    void test29_DT_NonLeap_NotDiv4() {
        // Rule: Không chia hết 4 -> Không nhuận
        assertEquals("1/3/2019", NextDate.getNextDate(28, 2, 2019));
    }

    // --- Logic Ngày cuối tháng/năm ---
    @Test
    void test30_DT_Month30_Day30() {
        // Tháng 4, 6, 9, 11: Ngày 30 -> Ngày 1 tháng sau
        assertEquals("1/7/2025", NextDate.getNextDate(30, 6, 2025));
    }

    @Test
    void test31_DT_Month30_DayLess30() {
        // Tháng 4, 6, 9, 11: Ngày < 30 -> Ngày + 1
        assertEquals("16/11/2025", NextDate.getNextDate(15, 11, 2025));
    }

    @Test
    void test32_DT_Month31_Day31() {
        // Tháng 1,3,5,7,8,10: Ngày 31 -> Ngày 1 tháng sau
        assertEquals("1/2/2025", NextDate.getNextDate(31, 1, 2025));
    }

    @Test
    void test33_DT_Month31_DayLess31() {
        // Tháng 1,3,5,7,8,10,12: Ngày < 31 -> Ngày + 1
        assertEquals("31/10/2025", NextDate.getNextDate(30, 10, 2025));
    }

    @Test
    void test34_DT_EndOfYear_Leap() {
        // 31/12 năm nhuận -> 1/1 năm sau
        assertEquals("1/1/2025", NextDate.getNextDate(31, 12, 2024));
    }

    @Test
    void test35_DT_EndOfYear_NonLeap() {
        // 31/12 năm thường -> 1/1 năm sau
        assertEquals("1/1/2026", NextDate.getNextDate(31, 12, 2025));
    }

    // --- Các trường hợp invalid logic cụ thể ---
    @Test
    void test36_DT_Invalid_FebLeap() {
        // Năm nhuận, ngày 30/2 -> Lỗi
        assertEquals("Invalid date 2/2024 (Max 29 day).", NextDate.getNextDate(30, 2, 2024));
    }

    @Test
    void test37_DT_Invalid_FebNonLeap() {
        // Năm thường, ngày 29/2 -> Lỗi
        assertEquals("Invalid date 2/2025 (Max 28 day).", NextDate.getNextDate(29, 2, 2025));
    }

    @Test
    void test38_DT_Invalid_Month30() {
        // Tháng 4, ngày 31 -> Lỗi
        assertEquals("Invalid date 4/2025 (Max 30 day).", NextDate.getNextDate(31, 4, 2025));
    }

    @Test
    void test39_DT_MaxYear_Transition() {
        // Chuyển giao năm 2999 -> 3000 (Hợp lệ)
        assertEquals("1/1/3000", NextDate.getNextDate(31, 12, 2999));
    }

    @Test
    void test40_DT_FebLeap_Day28() {
        // 28/2 năm nhuận -> 29/2
        assertEquals("29/2/2024", NextDate.getNextDate(28, 2, 2024));
    }

    // =========================================================================
    // IV. CÁC TRƯỜNG HỢP PICT (COMBINATORIAL)
    // =========================================================================
    
    @ParameterizedTest(name = "PICT Case {index}: {0}/{1}/{2} -> Expect: {3}")
    @CsvSource({
        "30, 4, 2024, 1/5/2024",
        "1, 2, 2024, 2/2/2024",
        "29, 2, 2024, 1/3/2024",
        "28, 2, 2025, 1/3/2025",
        "1, 12, 2025, 2/12/2025",
        "15, 12, 2024, 16/12/2024",
        "1, 4, 2025, 2/4/2025",
        "29, 12, 2025, 30/12/2025",
        "15, 4, 2025, 16/4/2025",
        "31, 12, 2024, 1/1/2025",
        "15, 2, 2024, 16/2/2024",
        "28, 4, 2024, 29/4/2024",
        "29, 4, 2024, 30/4/2024",
        "30, 12, 2025, 31/12/2025",
        "31, 12, 2025, 1/1/2026",
        "28, 12, 2025, 29/12/2025"
    })
    void test_PICT_NextDate_Generated(int day, int month, int year, String expectedResult) {
        assertEquals(expectedResult, NextDate.getNextDate(day, month, year));
    }
}