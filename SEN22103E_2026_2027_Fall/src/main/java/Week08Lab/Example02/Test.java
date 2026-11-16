/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week08Lab.Example02;

/**
 *
 * @author student
 */
public class Test {
    public static void main(String[] args) {
        Time time = new Time(22, 58, 59);
        time.what_is_time();
        time.increaseSecond();
        time.what_is_time();
        time.increaseMinute();
        time.what_is_time();
        time.increaseHour();
        time.what_is_time();
    }
}
