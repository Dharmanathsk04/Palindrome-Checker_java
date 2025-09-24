
import java.util.*;

public class PalindromeChecker {
    
public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    System.out.print("Enter a word : ");

    String word = sc.nextLine();

    word = word.toLowerCase();

    String reversed = "";

    for(int i = word.length() - 1; i >= 0; i--) {

        reversed += word.charAt(i);
    }

    if(word.equals(reversed)) {

        System.out.println(" is a palindrome !");
    }

    else{

        System.out.println("is not a palindrome !");
    }

    sc.close();
}

}
