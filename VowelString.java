import java.util.*;

public class VowelString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no of rows:");
        int row = sc.nextInt();
        System.out.println("Enter no of columns:");
        int col = sc.nextInt();

        String arr[][] = new String[row][col];
        System.out.println("Enter the elements of array:");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                arr[i][j] = sc.next().toLowerCase(); // Convert to lowercase directly
            }
        }

        // List to store strings starting with a vowel
        List<String> vowelStrings = new ArrayList<>();

        // Check each string
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (startsWithVowel(arr[i][j])) {
                    vowelStrings.add(arr[i][j]);
                }
            }
        }

        // Convert list to array (optional)
        String[] result = vowelStrings.toArray(new String[0]);

        // Print result
        System.out.println("Strings starting with a vowel:");
        for (String s : result) {
            System.out.println(s);
        }
    }

    // Helper method to check if a string starts with a vowel
    public static boolean startsWithVowel(String s) {
        if (s.isEmpty()) return false;
        char first = s.charAt(0);
        return "aeiou".indexOf(first) != -1;
    }
}
