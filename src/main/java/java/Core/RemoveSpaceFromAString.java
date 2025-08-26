package java.Core;

public class RemoveSpaceFromAString {


    /**
     Method Descriptions:
     removeExtraSpacesRegex:
     Uses trim() and a regex " +" to replace multiple consecutive spaces with a single space.
     Only normal spaces are targeted.

     removeExtraSpacesSplitJoin:
     Trims the string, splits it by one or more spaces using " +", then joins the parts with a single space.
     Efficient for normal spaces.

     removeExtraSpacesManual:
     Manually iterates over the characters, appending characters and ensuring only one space is added for consecutive spaces.
     Handles spaces only, no regex used.

     removeExtraWhitespaceRegex:
     Uses trim() and regex "\\s+" to replace multiple consecutive whitespace characters (spaces, tabs, newlines, etc.) with a single space.

     removeExtraWhitespaceSplitJoin:
     Similar to Method 2 but splits on all whitespace characters with "\\s+", then joins with a single space.
     Cleans up spaces, tabs, newlines, and other whitespace.

     */
    // Method 1: Using trim() and replaceAll regex for spaces only
    public static String removeExtraSpacesRegex(String str) {
        return str.trim().replaceAll(" +", " ");
    }

    // Method 2: Using split and join for spaces only
    public static String removeExtraSpacesSplitJoin(String str) {
        String[] parts = str.trim().split(" +");
        return String.join(" ", parts);
    }

    // Method 3: Manual iteration for spaces only
    public static String removeExtraSpacesManual(String str) {
        StringBuilder sb = new StringBuilder();
        boolean lastWasSpace = false;

        for (char ch : str.toCharArray()) {
            if (ch == ' ') {
                if (!lastWasSpace) {
                    sb.append(ch);
                    lastWasSpace = true;
                }
            } else {
                sb.append(ch);
                lastWasSpace = false;
            }
        }
        return sb.toString().trim();
    }

    // Method 4: Using trim() and replaceAll regex for all whitespace (\s includes space, tab, newline)
    public static String removeExtraWhitespaceRegex(String str) {
        return str.trim().replaceAll("\\s+", " ");
    }

    // Method 5: Using split and join for all whitespace
    public static String removeExtraWhitespaceSplitJoin(String str) {
        String[] parts = str.trim().split("\\s+");
        return String.join(" ", parts);
    }

    // Main method to test all methods
    public static void main(String[] args) {
        String testStr = "  This\t is  an \n example   string.  ";

        System.out.println("Original: [" + testStr + "]");
        System.out.println("Remove extra spaces (regex):         [" + removeExtraSpacesRegex(testStr) + "]");
        System.out.println("Remove extra spaces (split & join): [" + removeExtraSpacesSplitJoin(testStr) + "]");
        System.out.println("Remove extra spaces (manual):        [" + removeExtraSpacesManual(testStr) + "]");
        System.out.println("Remove all whitespace (regex):       [" + removeExtraWhitespaceRegex(testStr) + "]");
        System.out.println("Remove all whitespace (split & join):[" + removeExtraWhitespaceSplitJoin(testStr) + "]");
    }
}


