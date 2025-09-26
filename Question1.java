
// unique characters count nikalna
        /*
         * we have a string input = "dabbcabcd" and we have to find the length of the
         * shortest substring that contains all the unique characters of the input string.
         * 
         * my logic: first i found unique characters from the string and stored it in a variable
         * 
         * >>>Sir upar tak ka logic mereko smjh aarha tha maine apne se socha but
         *  uske baad thoda mushkil ho gya toh maine internet use krke but smjh ke code kiya hai<<<
         * 
         * then i will traverse the string with two loops and in the inner loop i will keep
         * adding characters to a variable until its length becomes equal to the length of unique characters
         * then i will check the length of the substring and update the shortest length variable
         */

public class Question1{
    public static void main(String[] args) {
        String strInput = "dabbcabcd";

        
        String unique = "";
        for (int i = 0; i < strInput.length(); i++) {
            if (unique.indexOf(strInput.charAt(i)) == -1) {
                unique += strInput.charAt(i);
            }
        }

        int required = unique.length();
        int shortestLength = strInput.length(); // yahi final answer hoga

        
        for (int i = 0; i < strInput.length(); i++) {
            String seen = "";
            for (int j = i; j < strInput.length(); j++) {
                char ch = strInput.charAt(j);
                if (seen.indexOf(ch) == -1) {
                    seen += ch;
                }
                if (seen.length() == required) {
                    shortestLength = Math.min(shortestLength, j - i + 1);
                    break; 
                }
            }
        }

        System.out.println("Shortest substring length = " + shortestLength);
    }

}