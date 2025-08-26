package java.Core;

public class Palindrome {


    // Method 1: Using head and tail pointers
    public static boolean isPalindrome(String s) {
        int head = 0;
        int tail = s.length() - 1;
        while (head < tail) {
            if (s.charAt(head) != s.charAt(tail)) {
                return false;
            }
            head++;
            tail--;
        }
        return true;
    }

    // Method 2: Using StringBuilder reverse()
    public static boolean isPalindromeWithStringBuilder(String s) {
        String reversed = new StringBuilder(s).reverse().toString();
        return s.equals(reversed);
    }


    public static boolean isPoli(String str){

        StringBuilder stringBuilder = new StringBuilder(str);

        return stringBuilder.reverse().equals(str);
    }


    public static boolean isPoli2(String str){

        String reversed ="";

        for (int i=str.length()-1; i>=0; i--){

            reversed += str.charAt(i);

        }
      return str.equals(reversed);


    }











    public static void main(String[] args) {
        String testWord = "racecar";

        System.out.println(testWord + " palindrome (head-tail method)? " + isPalindrome(testWord));
        System.out.println(testWord + " palindrome (StringBuilder method)? " + isPalindromeWithStringBuilder(testWord));

        String testWord2 = "hello";
        System.out.println(testWord2 + " palindrome (head-tail method)? " + isPalindrome(testWord2));
        System.out.println(testWord2 + " palindrome (StringBuilder method)? " + isPalindromeWithStringBuilder(testWord2));

        System.out.println("ffffffffffff      "+isPoli2(testWord));



        System.out.println("finallll method      "+ifItIsPoli(testWord));
    }





    public static boolean ifItIsPoli(String str){

        StringBuilder stringBuilder = new StringBuilder(str);
        return stringBuilder.reverse().toString().equals(str);
    }

//    public static boolean ifItIsPoli(String str){
//
//       String reversed ="";
//
//       for (int i=str.length()-1; i>=0; i--){
//           reversed = reversed + str.charAt(i);
//           System.out.println("aaaaaaaaaaaaaaaaaaaaaaaa          "+reversed);
//       }



       //return reversed.equals(str);
  //  }

















}
