/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package src.do_an_sw;

/**
 *
 * @author ADMIN
 */
public class KtraTamGiac {
    public static String Tamgiac(double a, double b, double c) {
        
        // 1. Kiểm tra tính hợp lệ và cạnh dương
        if (a <= 0 || b <= 0 || c <= 0) {
            return "Cac canh phai lon hon 0";
        }
        
        // Kiểm tra Bất đẳng thức tam giác
        if (a + b <= c || a + c <= b || b + c <= a) {
            return "Khong phai la tam giac";
        }

        // Kiểm tra Tam giác đều 
        if (a == b && b == c) {
            return "Tam giac deu";
        } 
        
        //  Kiểm tra Tam giác vuông 
        double a2 =  a * a;
        double b2 =  b * b;
        double c2 =  c * c;
        if (a2 + b2 == c2 || a2 + c2 == b2 || b2 + c2 == a2) {
            
            // Nếu nó là tam giác vuông, kiểm tra xem nó có phải là Vuông Cân không.
            if (a == b || a == c || b == c) {
                 return "Tam giac vuong can";
            } else {
                 return "Tam giac vuong";
            }
        }
        
        // Kiểm tra Tam giác cân 
        // Chỉ còn là Tam giác Cân thường
        if (a == b || a == c || b == c) {
            return "Tam giac can";
        } 
        
        // Tam giác thường 
        // Trường hợp còn lại: Tam giác thường
        return "Tam giac thuong";
    }
    
    
}
