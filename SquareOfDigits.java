import java.util.*;
public class SquareOfDigits{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int num = sc.nextInt();

        int squareSum=0;
        while(num>0){
            int digit = num%10;
            num=num/10;
            squareSum = squareSum+(digit*digit);
        }

        System.out.println("sum of square digits: "+squareSum);
        sc.close();
    }
}