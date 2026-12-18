import java.util.Scanner;

public class Ques4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter five numbers to add all");
        int sum =0, n =5;
        for (int i = 0; i <n; i++) {
            int num = sc.nextInt();
            sum+= num;
        }
        System.out.println("sum of all numbers "+sum);
    }   
}
