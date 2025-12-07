package src.do_an_sw;
public class NextDate {

    //Ktra năm nhuận
    private static boolean isLeap(int year) {
        // Năm nhuận là năm chia hết cho 4, ngoại trừ những năm chia hết cho 100 
        // nhưng không chia hết cho 400.
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    public static String getNextDate(int day, int month, int year) {
        
        // Kiểm tra tính hợp lệ của Phạm vi (Phạm vi Năm: 1582 <= year <= 3000)
        if (year < 1582 || year > 3000) {
            return "Nam nam ngoai pham vi (1582 - 3000).";
        }
        if (month < 1 || month > 12) {
            return "Thang khong hop le (1 - 12).";
        }
        if (day < 1 || day > 31) {
            return "Ngay khong hop le (1 - 31).";
        }

        // Khởi tạo các biến cho ngày kế tiếp
        int nextDay = day;
        int nextMonth = month;
        int nextYear = year;
        
        // Xác định số ngày tối đa trong tháng hiện tại
        int maxDays;

        if (month == 4 || month == 6 || month == 9 || month == 11) {
            maxDays = 30;
        } else if (month == 2) {
            // Tháng 2
            if (isLeap(year)) {
                maxDays = 29; // Năm nhuận
            } else {
                maxDays = 28; // Năm thường
            }
        } else {
            // Tháng có 31 ngày (Các tháng còn lại)
            maxDays = 31;
        }

        // Ktra tính hợp lệ của Ngày so với Tháng
        if (day > maxDays) {
            return "Ngay khong hop le " + month + "/" + year + 
                   " (Toi da " + maxDays + " ngay).";
        }

        // Ngày Kế Tiếp
        if (day < maxDays) {
            // Ngày thường (Chỉ tăng ngày)
            nextDay = day + 1;
        } else {
            // Ngày cuối tháng
            nextDay = 1;

            if (month < 12) {
                // Ngày cuối tháng, chưa phải cuối năm (Tăng tháng)
                nextMonth = month + 1;
            } else {
                // Ngày cuối cùng của năm (31/12)
                nextMonth = 1;
                
                // Giới hạn năm: Đảm bảo không vượt quá 3000
                if (year < 3000) {
                    nextYear = year + 1;
                } else {
                    return "Khong the tinh ngay ke tiep (Da dat gioi han nam 3000)";
                }
            }
        }

        // Trả về kết quả
        return nextDay +"/"+ nextMonth + "/"+ nextYear;
    }
}