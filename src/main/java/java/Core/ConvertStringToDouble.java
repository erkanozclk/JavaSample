package java.Core;

public class ConvertStringToDouble {


    // Method to convert String to Double with error handling
    public static Double convertStringToDouble(String str) {
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format for input: \"" + str + "\"");
            return null;  // or you can choose to return a default value like 0.0
        }
    }

    public static Double convert(String str){

        try {
            Double cd = Double.parseDouble(str);
            return cd;
        }catch (Exception e){
            System.out.println(" it is invalid number");
            return null;
        }
    }



    public static void main(String[] args) {
        String validInput = "123.45";
        String invalidInput = "abc123";

        System.out.println("CCCCCCCCCCCCCC   : "+convert(validInput));

        Double result1 = convertStringToDouble(validInput);
        if (result1 != null) {
            System.out.println("Converted value: " + result1);
        }

        Double result2 = convertStringToDouble(invalidInput);
        if (result2 != null) {
            System.out.println("Converted value: " + result2);
        }
    }


    /**
     * Explanation:
     * convertStringToDouble tries to parse the string.
     *
     * If parsing fails, it prints an error and returns null.
     *
     * In main, we call this method with a valid and invalid string and check for null before printing.
     *
     * **/
}


