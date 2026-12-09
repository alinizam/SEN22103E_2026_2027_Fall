/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week11Theory.Example01;

/**
 *
 * @author ali.nizam
 */
class Bill {
    Customer c;
    BillItem[] items;
    int getTotalPrice(Product p){
        int totalPrice=0;
        for (BillItem item : items) {
            if (item.p!=null && item.p==p){
                totalPrice+=item.p.productPrice;
            }
        }
        return totalPrice;
    }
}
