import java.io.*;
public class OddEven{
    public static String checkOddEven(int number) {
        if (number % 2 == 0) {
            return "Even";
        } else {
            return "Odd";
        }
    }

    public static void main(String[] args) {
        int num = 7; // You can change this value to test
        System.out.println("Number " + num + " is " + checkOddEven(num));
    }
}