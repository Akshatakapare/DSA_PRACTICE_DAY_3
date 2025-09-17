import java.util.*;
public class reverseNum {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int num = sc.nextInt();
        int reverse=0;
        while(num>0){
            int digit =num%10;
            num=num/10;
            reverse=reverse*10+digit;
        }
        System.out.println("Reverse number is: "+reverse);
        sc.close();
    }
}
