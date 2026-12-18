import java.util.Scanner;

public class Ques3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
          int largest = Integer.MIN_VALUE;
          System.out.println("Enter 5 numbers:");
          for (int i = 1; i<=5; i++) {
              int num = sc.nextInt();
              if (num > largest) {
                  largest = num;
              }
          }
          System.out.println("Largest Number = " + largest);
    } 
}
