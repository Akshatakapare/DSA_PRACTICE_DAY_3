import java.util.*;
public class StrongNum {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int num = sc.nextInt();
        int n=num;

        int sum=0;
        while(num>0){
            int fact=1;
            int digit=num%10;
            for(int i=1;i<=digit;i++){
                fact=fact*i;
            }
            sum=sum+fact;
            num=num/10;
        }
        if(n==sum){
            System.out.println("Strong number");
        }
        else{
            System.out.println("Not Strong number");
        }

        sc.close();
       
    }    
}
