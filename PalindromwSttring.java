public class PalindromwSttring {
    public static void main(String[]args){
        String arr[]={"akshata","pranita","aba","nidhu","nayan"};
        for(String i:arr){
            StringBuilder sb = new StringBuilder(i);
            sb.reverse();
            String rev = sb.toString();
            if(rev.equals(i)){
                System.out.println("First Palindrome string is: "+i);
                break;
            }
        }
    }
}
