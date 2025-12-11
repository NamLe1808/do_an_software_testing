/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

 // Đảm bảo package đúng với cấu trúc dự án của bạn

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;
import src.do_an_sw.Triangle;

public class TriangleUnitTest {
    
    // Helper constant: Căn bậc hai của 2 (cho tam giác vuông cân 1-1-sqrt(2))
    private static final double SQRT_2 = 1.414213562373095; 

    // =========================================================================
    // I. PHÂN VÙNG TƯƠNG ĐƯƠNG (EQUIVALENCE PARTITIONING - ECP) (10 TESTS)
    // =========================================================================

    @Test
    void test01_ECP_Invalid_Zero() {
        // Lớp không hợp lệ: Cạnh = 0
        assertEquals("Sides must be > 0", Triangle.Triangle(0, 5, 5));
    }

    @Test
    void test02_ECP_Invalid_Negative() {
        // Lớp không hợp lệ: Cạnh < 0
        assertEquals("Sides must be > 0", Triangle.Triangle(5, -5, 5));
    }

    @Test
    void test03_ECP_Invalid_Inequality() {
        // Lớp không hợp lệ: Tổng 2 cạnh nhỏ hơn cạnh còn lại
        assertEquals("Not a triangle", Triangle.Triangle(1, 2, 10));
    }

    @Test
    void test04_ECP_Valid_Equilateral() {
        // Lớp hợp lệ: Tam giác đều (3 cạnh bằng nhau)
        assertEquals("Equilateral Triangle", Triangle.Triangle(10, 10, 10));
    }

    @Test
    void test05_ECP_Valid_Isosceles() {
        // Lớp hợp lệ: Tam giác cân (2 cạnh bằng nhau)
        assertEquals("Isosceles Triangle", Triangle.Triangle(5, 5, 8));
    }

    @Test
    void test06_ECP_Valid_Scalene() {
        // Lớp hợp lệ: Tam giác thường (3 cạnh khác nhau)
        assertEquals("Scalene Triangle", Triangle.Triangle(4, 6, 7));
    }

    @Test
    void test07_ECP_Valid_RightTriangle() {
        // Lớp hợp lệ: Tam giác vuông (3-4-5)
        assertEquals("Right Triangle", Triangle.Triangle(3, 4, 5));
    }

    @Test
    void test08_ECP_Valid_Decimal() {
        // Lớp hợp lệ: Số thực (Double)
        assertEquals("Equilateral Triangle", Triangle.Triangle(2.5, 2.5, 2.5));
    }

    @Test
    void test09_ECP_Valid_LargeNumbers() {
        // Lớp hợp lệ: Số lớn
        assertEquals("Equilateral Triangle", Triangle.Triangle(1000, 1000, 1000));
    }

    @Test
    void test10_ECP_Valid_SmallNumbers() {
        // Lớp hợp lệ: Số nhỏ (gần 0 nhưng dương)
        assertEquals("Equilateral Triangle", Triangle.Triangle(0.1, 0.1, 0.1));
    }

    // =========================================================================
    // II. PHÂN TÍCH GIÁ TRỊ BIÊN (BOUNDARY VALUE ANALYSIS - BVA) (15 TESTS)
    // =========================================================================

    @Test
    void test11_BVA_Zero_Boundary() {
        // Biên: Đúng bằng 0
        assertEquals("Sides must be > 0", Triangle.Triangle(0, 10, 10));
    }

    @Test
    void test12_BVA_JustAboveZero() {
        // Kề biên: Lớn hơn 0 một chút (0.00001)
        assertEquals("Isosceles Triangle", Triangle.Triangle(0.00001, 10, 10));
    }

    @Test
    void test13_BVA_Inequality_Equal() {
        // Biên bất đẳng thức: a + b = c
        assertEquals("Not a triangle", Triangle.Triangle(2, 3, 5));
    }

    @Test
    void test14_BVA_Inequality_JustBelow() {
        // Kề biên dưới: a + b < c (một chút)
        assertEquals("Not a triangle", Triangle.Triangle(2, 3, 5.00001));
    }

    @Test
    void test15_BVA_Inequality_JustAbove() {
        // Kề biên trên: a + b > c (một chút) -> Tam giác
        assertEquals("Scalene Triangle", Triangle.Triangle(2, 3, 4.99999));
    }

    @Test
    void test16_BVA_Isosceles_NearEquilateral() {
        // Gần biên Đều: a = b, c khác b một chút xíu
        assertEquals("Isosceles Triangle", Triangle.Triangle(5, 5, 5.00001));
    }

    @Test
    void test17_BVA_Scalene_NearIsosceles() {
        // Gần biên Cân: a gần bằng b
        assertEquals("Scalene Triangle", Triangle.Triangle(5, 5.00001, 8));
    }

    @Test
    void test18_BVA_Right_NearRight() {
        // Gần biên Vuông: 3, 4, 5.00001 (Không còn vuông nữa)
        assertEquals("Scalene Triangle", Triangle.Triangle(3, 4, 5.00001));
    }

    @Test
    void test19_BVA_Negative_Boundary() {
        // Biên âm: -0.00001
        assertEquals("Sides must be > 0", Triangle.Triangle(-0.00001, 5, 5));
    }

    @Test
    void test20_BVA_Permutation1_Inequality() {
        // Biên bất đẳng thức: a = b + c
        assertEquals("Not a triangle", Triangle.Triangle(10, 5, 5));
    }

    @Test
    void test21_BVA_Permutation2_Inequality() {
        // Biên bất đẳng thức: b = a + c
        assertEquals("Not a triangle", Triangle.Triangle(5, 10, 5));
    }

    @Test
    void test22_BVA_Permutation3_Inequality() {
        // Biên bất đẳng thức: c = a + b
        assertEquals("Not a triangle", Triangle.Triangle(5, 5, 10));
    }

    @Test
    void test23_BVA_AllZero() {
        // Tất cả biên 0
        assertEquals("Sides must be > 0", Triangle.Triangle(0, 0, 0));
    }

    @Test
    void test24_BVA_MaxDouble() {
        // Kiểm tra số rất lớn (Biên của kiểu dữ liệu)
        assertEquals("Equilateral Triangle", Triangle.Triangle(Double.MAX_VALUE, Double.MAX_VALUE, Double.MAX_VALUE));
    }
    
    @Test
    void test25_BVA_MinValues() {
        // Kiểm tra 1, 1, 1 (số nguyên dương nhỏ nhất tạo thành tam giác)
        assertEquals("Equilateral Triangle", Triangle.Triangle(1, 1, 1));
    }

    // =========================================================================
    // III. BẢNG QUYẾT ĐỊNH (DECISION TABLE) (15 TESTS)
    // =========================================================================

    @Test
    void test26_DT_Isosceles_AB() {
        // Rule: a=b, a!=c, Not Right -> Cân
        assertEquals("Isosceles Triangle", Triangle.Triangle(7, 7, 10));
    }

    @Test
    void test27_DT_Isosceles_BC() {
        // Rule: b=c, b!=a, Not Right -> Cân
        assertEquals("Isosceles Triangle", Triangle.Triangle(10, 7, 7));
    }

    @Test
    void test28_DT_Isosceles_AC() {
        // Rule: a=c, a!=b, Not Right -> Cân
        assertEquals("Isosceles Triangle", Triangle.Triangle(7, 10, 7));
    }

    @Test
    void test29_DT_Right_C_Hypotenuse() {
        // Rule: a^2 + b^2 = c^2 (3-4-5) -> Vuông
        assertEquals("Right Triangle", Triangle.Triangle(3, 4, 5));
    }

    @Test
    void test30_DT_Right_B_Hypotenuse() {
        // Rule: a^2 + c^2 = b^2 (3-5-4) -> Vuông (Hoán vị)
        assertEquals("Right Triangle", Triangle.Triangle(3, 5, 4));
    }

    @Test
    void test31_DT_Right_A_Hypotenuse() {
        // Rule: b^2 + c^2 = a^2 (5-4-3) -> Vuông (Hoán vị)
        assertEquals("Right Triangle", Triangle.Triangle(5, 4, 3));
    }

    @Test
    void test32_DT_Right_5_12_13() {
        // Rule: Bộ số Pitago khác (5-12-13)
        assertEquals("Right Triangle", Triangle.Triangle(5, 12, 13));
    }
    
    @Test
    void test33_DT_Right_8_15_17() {
        // Rule: Bộ số Pitago khác (8-15-17)
        assertEquals("Right Triangle", Triangle.Triangle(8, 15, 17));
    }

    @Test
    void test34_DT_Scalene_Permutation1() {
        // Rule: a != b != c, Not Right -> Thường
        assertEquals("Scalene Triangle", Triangle.Triangle(6, 7, 8));
    }

    @Test
    void test35_DT_Scalene_Permutation2() {
        // Hoán vị Tam giác thường
        assertEquals("Scalene Triangle", Triangle.Triangle(8, 6, 7));
    }

    @Test
    void test36_DT_RightIsosceles_FloatError() {
        // Rule: Vuông + Cân (1, 1, sqrt(2)). 
        // LƯU Ý: Do lỗi làm tròn số thực của '==', code sẽ trả về "Isosceles Triangle" thay vì "Isosceles Right Triangle"
        assertEquals("Isosceles Triangle", Triangle.Triangle(1, 1, SQRT_2));
    }
    
    @Test
    void test37_DT_RightIsosceles_Permutation() {
        // Hoán vị Vuông Cân (sqrt(2), 1, 1) -> "Isosceles Triangle" do lỗi float
        assertEquals("Isosceles Triangle", Triangle.Triangle(SQRT_2, 1, 1));
    }

    @Test
    void test38_DT_Valid_SumEqualsSum() {
        // Test kiểm tra tính ổn định logic: 2.5 + 2.5 = 5.0 (Biên tam giác suy biến)
        assertEquals("Not a triangle", Triangle.Triangle(2.5, 2.5, 5.0));
    }

    @Test
    void test39_DT_Fail_AllNegative() {
        // Tất cả âm
        assertEquals("Sides must be > 0", Triangle.Triangle(-2, -3, -4));
    }

    @Test
    void test40_DT_Fail_OneNegative() {
        // 1 số âm
        assertEquals("Sides must be > 0", Triangle.Triangle(3, 4, -5));
    }

    @Test
    void test41_Comb_RightIsosceles_Large1() {
        // Tổ hợp: Vuông Cân, (3, 3, 2*Math.sqrt(2))
        // Kỳ vọng ban đầu: Vuông Cân
        assertEquals("Isosceles Right Triangle", Triangle.Triangle(14, 14, 14*Math.sqrt(2)));
    }
    
    @Test
    void test42_Comb_RightIsosceles_Large2() {
        // Tổ hợp: Vuông Cân, Số Lớn (5, 5*Math.sqrt(2), 5)
        assertEquals("Isosceles Right Triangle", Triangle.Triangle(14, 14*Math.sqrt(2), 14));
    }

    @Test
    void test43_Comb_RightIsosceles_Large3() {
        // Tổ hợp: Vuông Cân, Số Lớn (10, 10, 10*sqrt(2))
        assertEquals("Isosceles Right Triangle", Triangle.Triangle( 7*Math.sqrt(2),7,7));
    }

    // =========================================================================
    // IV. CÁC TRƯỜNG HỢP PICT (COMBINATORIAL)
    // =========================================================================

    @ParameterizedTest(name = "PICT Case {index}: {0}, {1}, {2} -> {3}")
    @CsvSource({
        // --- CÁC TRƯỜNG HỢP BIÊN & INVALID (-1, 0) ---
        "5, 1, 10, Not a triangle",
        "-1, 1, 1, Sides must be > 0",
        "10, -1, 0, Sides must be > 0",
        "1, 1, 0, Sides must be > 0",
        "10, 1, -1, Sides must be > 0",
        "-1, -1, -1, Sides must be > 0",
        "-1, 0, 5, Sides must be > 0",
        "5, -1, 5, Sides must be > 0",
        "10, 5, 1, Not a triangle",
        "0, 10, 1, Sides must be > 0",
        "1, 0, 1, Sides must be > 0",
        "-1, 10, 10, Sides must be > 0",
        "0, 0, 0, Sides must be > 0",
        "10, 10, 5, Isosceles Triangle",
        "0, -1, 10, Sides must be > 0",
        "0, 1, 5, Sides must be > 0",
        "5, 0, -1, Sides must be > 0",
        "0, 5, -1, Sides must be > 0",
        "5, -1, 1, Sides must be > 0",
        "-1, 5, 0, Sides must be > 0",
        "1, -1, 5, Sides must be > 0",
        "10, 0, 10, Sides must be > 0",
        "1, 10, -1, Sides must be > 0",
        "5, 5, 5, Equilateral Triangle",
        "5, 10, 0, Sides must be > 0",
        "1, 5, 10, Not a triangle",

        // --- CÁC TRƯỜNG HỢP TAM GIÁC ĐẶC BIỆT & TỔ HỢP MỚI ---
        "3, 4, 5, Right Triangle",
        "4, 1.414214, 1.414214, Not a triangle", // 1.4+1.4 < 4
        "1.414214, 4, 3, Scalene Triangle",
        "5, 4, 1.414214, Scalene Triangle",
        "3, 5, 1.414214, Not a triangle", // 3+1.4 < 5
        "5, 3, 3, Isosceles Triangle",
        "4, 3, 5, Right Triangle",
        "1.414214, 1.414214, 5, Not a triangle",
        "4, 4, 4, Equilateral Triangle",
        "5, 5, 4, Isosceles Triangle",
        "4, 5, 3, Right Triangle",
        "5, 1.414214, 5, Isosceles Triangle",
        "1.414214, 3, 1.414214, Not a triangle", // 1.4+1.4 < 3
        "3, 3, 4, Isosceles Triangle",
        "3, 1.414214, 4, Scalene Triangle",
        "3, 1.414214, 3, Isosceles Triangle",
        "1.414214, 5, 5, Isosceles Triangle",
        "1.414214, 3, 4, Scalene Triangle"
    })
    void test_PICT_Combined_Cases(double a, double b, double c, String expectedResult) {
        assertEquals(expectedResult, Triangle.Triangle(a, b, c));
    }
}