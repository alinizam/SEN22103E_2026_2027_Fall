/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Week08Lab.Example02;

/**
 *
 * @author student
 */
public class Time {

    /**
     * @param args the command line arguments
     */
    int hour;
    int minute;
    int second;
    
    Time(int h, int m, int s) {
        hour = h;
        minute = m;
        second = s;
    }
    
    void increaseHour() {
        if (hour < 23) {
            hour++;
        }
        else {
            hour = 0;
        }
    }
    void increaseMinute() {
        if (minute < 59) {
            minute++;
        }
        else {
            minute = 0;
            hour++;
        }
    }
    void increaseSecond() {
        if (second < 59) {
            second++;
        }
        else {
            second = 0;
            minute++;
        }
    }
    void what_is_time() {
        System.out.println(hour + ":" + minute + ":" + second);
    }
}
