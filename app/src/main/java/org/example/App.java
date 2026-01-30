package org.example;
import java.util.Scanner;
public class App {
  public int getInput(int min, int max, String message) {
    var scanner = new Scanner(System.in);
    System.out.println("Please enter a value");
    int input_number = scanner.nextInt();
    if(min < 0 && max < 0){
        while (input_number < max || input_number > min){
            System.out.println(message);
            System.out.println("Please enter a value");
            input_number = scanner.nextInt();
        }
    }
    else{
        while (input_number < min || input_number > max){
            System.out.println(message);
            System.out.println("Please enter a value");
            input_number = scanner.nextInt();
        }
    }

    System.out.println("The value chosen by the user is " + input_number);
     return input_number;
  }

  public static void main(String[] args) {
    var app = new App();
    int num = app.getInput(20, 30, "Your input should be between 20 and 30!");
    if(num > 20 && num < 30) System.out.println("The Program Worked Successfully!");
    else System.out.println("The Program Made a Mistake!");

    int num_2 = app.getInput(30, 30, "Your input should be 30!");
    if(num_2 == 30) System.out.println("The Program Worked Successfully!");
    else System.out.println("The Program Made a Mistake!");

    int num_3 = app.getInput(-20, -30, "Your input should be between -20 and -30!");
    if(num_3 < -20 && num_3 > -30) System.out.println("The Program Worked Successfully!");
    else System.out.println("The Program Made a Mistake!");

    int num_4 = app.getInput(-20, 30, "Your input should be between -20 and 30!");
    if(num_4 > -20 && num_4 < 30) System.out.println("The Program Worked Successfully!");
    else System.out.println("The Program Made a Mistake!");
  }
}
