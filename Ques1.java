import java.util.Scanner;

public class Ques1 {
    
    public static void main(String[] args) {
        int a,b,c;
        System.out.println("enter two numbers");
        Scanner sc = new Scanner(System.in);
        a=sc.nextInt();
        b=sc.nextInt();
        
        c=(a+b)/2;
        System.out.println("average of two numbers are :"+c);
        sc.close();  
    }
}
