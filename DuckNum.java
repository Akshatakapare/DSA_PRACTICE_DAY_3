import java.util.*;
public class DuckNum {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number:");
        int num =sc.nextInt();
        boolean flag=false;
        while(num>0){
            int digit=num%10;
            num=num/10;
            if(digit==0){
                flag=true;
                break;
            }
        }
        if(flag){
            System.out.println("Duck number.");
        }
        else{
            System.out.println("Not duck number.");
        }
        sc.close();
    }
}
