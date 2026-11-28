
public class Main {
    public static void main(String[] args) {
        String s = "Hello";
        String str = " This string has space   ";
        // String Methods

        // 1. length() - gets the length of string
        System.out.println(s.length());
        // 2. charAt(i) - get the character at index
        System.out.println(s.charAt(2));
        // 3. substring(a,b) - Extract the part of string
        System.out.println(s.substring(0, 2));
        // 4. equals() - Compares string content
        System.out.println(s.equals("Hello"));
        // 5. equalIgnoreCase() - Compare ignoring case
        System.out.println(s.equalsIgnoreCase("hello"));
        // 6. toLowerCase() - Covert to lowercase
        System.out.println(s.toLowerCase());
        // 7. toUperCase() - Converts to uppercase
        System.out.println(s.toUpperCase());
        // 8. indexOf() - Find the charcater position
        System.out.println(s.indexOf('l'));
        // 9. contains() - Check if substring is present 
        System.out.println(s.contains("llo"));
        // 10. trim() - Remove leading/trailing whitespace
        System.out.println(str.trim());
        // 11. replace() - Replace character or sequence
        System.out.println(s.replace('e', 'b'));
        
    }
}
