/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week11Theory.Example01;

import java.util.ArrayList;

/**
 *
 * @author ali.nizam
 */
public class Customer {

    ArrayList<Bill> bills = new ArrayList<>();

    int getDiscountCount() {
        int count = 0;
        for (Bill bill : bills) {
            for (BillItem item : bill.items) {
                if (item.salesPrice < item.p.productPrice) {
                    count++;
                }
            }
        }
        return count;
    }
    
     int getDiscountCount1() {
        int count = 0;
        for (Bill bill : bills) {
            int totalSalesPrice=0;
            int totalProductPrice=0;
            
            for (BillItem item : bill.items) {
                totalSalesPrice+=item.salesPrice;
                totalProductPrice+=item.p.productPrice;       
            }
            if (totalSalesPrice < totalProductPrice) {
                    count++;
            }
        }
        return count;
    }
    
    
    
}
