package dsa;
public class UniqueCharacters {
    public static void main(String[] args) {
        String input = "success";
        System.out.println("Unique characters in '" + input + "':");
        printUniqueCharacters(input);
    }
    
    public static void printUniqueCharacters(String str) {
        if (str == null || str.isEmpty()) {
            System.out.println("Input string is empty or null");
            return;
        }
        
        System.out.print("Unique characters: ");
        for (int i = 0; i < str.length(); i++) {
            char currentChar = str.charAt(i);
            // Check if first and last index of the character are the same
            if (str.indexOf(currentChar) == str.lastIndexOf(currentChar)) {
                System.out.print(currentChar + " ");
            }
        }
        System.out.println();
    }
}