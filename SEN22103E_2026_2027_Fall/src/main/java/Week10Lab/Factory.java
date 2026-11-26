/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week10Lab;

import java.util.ArrayList;

/**
 *
 * @author ali.nizam
 */
public class Factory {

    Product[] products = new Product[5];
    ArrayList<Employee> employees = new ArrayList<>();

    void addProduct(Product p, int i) {
        products[i] = p;
    }

    void removeProduct(String title) {
        for (int i = 0; i < products.length; i++) {
            if (products[i] != null && products[i].title.equals(title)) {
                products[i] = null;
            }
        }
    }

    int getProductCount() {
        int count = 0;
        for (Product product : products) {
            if (product != null) {
                count++;
            }
        }
        /*
        for (int i = 0; i < products.length; i++) {
             if (products[i]!=null){
                count++;
            }
        }*/

        return count;
    }

    int getProductTotalProice() {
        int total = 0;
        for (int i = 0; i < products.length; i++) {
            if (products[i] != null) {
                total = total + products[i].price;
            }
        }
        return total;
    }

    void addEmployee(Employee e) {
        employees.add(e);
    }

    void removeProductUnderPrice(int price) {
        for (int i = 0; i < products.length; i++) {
            if (products[i] != null && products[i].price < price) {
                products[i] = null;
            }
        }
    }

    void remoceEmployee(Employee e) {
        employees.remove(e);
    }

    /* Write a method for Factory that increases the price of a 
     product with given title by a given value. 
      If the price of the product is less than 5 
    increase it's price by additional 2. Return the total price increase.
     */
    int increaseProductPrice(Product p, int inc) {
        int totalInc = 0;
        for (int i = 0; i < products.length; i++) {
            if (products[i] == p && products[i].price < 5) {
                products[i].price += inc + 2;
                totalInc = inc + 2;
            } else {
                products[i].price += inc;
                totalInc = inc;
            }
        }
        return totalInc;
    }
    
    //Write a assignproduct(firstName, lastName, product) 
    //method for Factory that assigns the given product to 
    //Employee with given name values.
    void assignProduc(String firstName, String lastName, Product p){
        for (Employee e : employees) {
            if (e.firstName.equals(firstName)&&e.lastName.equals(lastName)){
                e.products.add(p);
            }
        }
    }
}
