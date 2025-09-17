import java.util.*;
public class ArmstrongNum {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number:");
        int num = sc.nextInt();
        int n =num;

        int sum=0;

        int count=0;
        while(num>0){
            int digit=num%10;
            num=num/10;
            count++;
        }
        num=n;
        while(num>0){
            int digits=num%10;
            num=num/10;
            int powDigit=1;
            for(int i=1;i<=count;i++){
                powDigit=powDigit*digits;
            }
            sum=sum+powDigit;
        }
        if(n==sum){
            System.out.println("Armstrong number.");
        }
        else{
            System.out.println("Not Armstrong number.");
        }
        sc.close();
    }
}
