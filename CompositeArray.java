import java.util.*;
public class CompositeArray {
    public static void main(String[]args){
        int arr[]={2,3,1,4,5};
        ArrayList<Integer>compList=new ArrayList<Integer>();

        for(int i:arr){
            if (i <= 3) continue;
            for(int j=2;j<=i/2;j++){
                if(i%j==0){
                   compList.add(i);
                   break;
                }
            }
        }
        compList.toArray();
        System.out.println(compList.toString());
    }
}
