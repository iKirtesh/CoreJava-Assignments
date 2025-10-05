package Day_08;

import java.util.*;
import java.text.*;

public class StringAPIDemo {
    public static void main(String[] args) throws Exception {
        // String Basics
        System.out.println("=== STRING BASICS ===");
       
        // String Immutability
        String s1 = "Hello";
        s1.concat(" World");
        System.out.println("Immutable: " + s1); // Will still print "Hello"
        s1 = s1.concat(" World");
        System.out.println("After concat assign: " + s1);

        // == vs equals
        String a = "Java";
        String b = new String("Java");
        System.out.println("a==b : " + (a==b));        // false (different references)
        System.out.println("a.equals(b) : " + a.equals(b)); // true (same content)

        // String Literals vs Objects
        String lit1 = "Test";
        String lit2 = "Test";
        String nonLit = new String("Test");
        System.out.println("lit1==lit2 : " + (lit1==lit2));     // true (string pool)
        System.out.println("lit1==nonLit : " + (lit1==nonLit)); // false

        // String Methods
        System.out.println("\n=== STRING METHODS ===");
        String str = "  Java Programming Language  ";
        
        // Character access
        System.out.println("charAt(2): " + str.charAt(2));
        
        // Comparison
        System.out.println("compareTo(\"Java\"): " + str.compareTo("Java"));
        
        // Searching
        System.out.println("contains(\"gram\"): " + str.contains("gram"));
        System.out.println("isEmpty: " + str.isEmpty());
        System.out.println("isBlank: " + "   ".isBlank());
        
        // Conversion
        char[] arr = {'H','i'};
        System.out.println("copyValueOf: " + String.copyValueOf(arr));
        System.out.println("format: " + String.format("Pi=%.2f", Math.PI));
        System.out.println("getBytes length: " + str.getBytes().length);
        System.out.println("toCharArray: " + Arrays.toString(str.toCharArray()));
        
        // Case conversion
        System.out.println("toLowerCase: " + str.toLowerCase());
        
        // Searching
        System.out.println("indexOf('a'): " + str.indexOf('a'));
        System.out.println("lastIndexOf('a'): " + str.lastIndexOf('a'));
        
        // Splitting and replacing
        System.out.println("split(' '): " + Arrays.toString(str.split(" ")));
        System.out.println("replace a->A: " + str.replace('a','A'));
        
        // Checking
        System.out.println("startsWith('Java'): " + str.trim().startsWith("Java"));
        System.out.println("endsWith('age'): " + str.trim().endsWith("age"));
        
        // Length
        System.out.println("length: " + str.length());
        
        // String pool
        System.out.println("intern: " + str.trim().intern());
        
        // Trimming
        System.out.println("trim: [" + str.trim() + "]");
        System.out.println("strip: [" + str.strip() + "]");
        System.out.println("stripLeading: [" + str.stripLeading() + "]");
        System.out.println("stripTrailing: [" + str.stripTrailing() + "]");

        // StringBuilder
        System.out.println("\n=== STRINGBUILDER ===");
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder("Hello");
        StringBuilder sb3 = new StringBuilder(50);
        
        // Modifying StringBuilder
        sb2.append(" World");
        System.out.println("append: " + sb2);
        
        sb2.insert(5, " Java");
        System.out.println("insert: " + sb2);
        
        sb2.replace(0,5,"Hi");
        System.out.println("replace: " + sb2);
        
        sb2.delete(2,6);
        System.out.println("delete: " + sb2);
        
        sb2.reverse();
        System.out.println("reverse: " + sb2);
        
        // Capacity and length
        System.out.println("capacity: " + sb3.capacity());
        System.out.println("length: " + sb2.length());

        // String comparison tricks
        System.out.println("\n=== TRICK QUESTIONS ===");
        String t1 = "abc";
        String t2 = "ab" + "c";
        System.out.println("t1==t2 : " + (t1==t2));  // true (compile-time constant)
        
        String t3 = "ab";
        String t4 = t3 + "c";
        System.out.println("t1==t4 : " + (t1==t4));  // false (runtime concatenation)
        System.out.println("t1.equals(t4) : " + t1.equals(t4)); // true

        // Date/Time Handling
        System.out.println("\n=== DATE / TIME ===");
        Date now = new Date();
        System.out.println("Current Date: " + now);
        System.out.println("getTime (millis): " + now.getTime());

        // Formatting dates
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        System.out.println("Formatted: " + sdf.format(now));

        // Parsing dates
        String dateStr = "09-09-2025 10:30:00";
        Date parsed = sdf.parse(dateStr);
        System.out.println("Parsed Date: " + parsed);

        // Localized date formatting
        DateFormat df = DateFormat.getDateInstance(DateFormat.LONG, Locale.US);
        System.out.println("DateFormat (LONG): " + df.format(now));
    }
}
