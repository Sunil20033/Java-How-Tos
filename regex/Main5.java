import java.util.regex.*;

public class Main5{
    public static void main(String[] args){
        String text = "Java 123 python";
        String re = "\\d+";

        Pattern pat = Pattern.compile(re);
        Matcher matcher = pat.matcher(text);

        if (matcher.find()){
            System.out.println("Text found = "+matcher.group());
        } else {
            System.out.println("Given Pattern Not Found");
        }
    }
}

//find()  --> Checks if the pattern exists anywhere in the text
//matches() --> checks if the entire text matches the pattern
//lookingAt() --> checks if the begining of the text matches the pattern
//start()  --> Returns the string index of the match
//end()   --> Returns the ending index of the match
//group() --> Returns the matched substring
//string.replaceAll()
//

//Flags
//Pattern.CASE_INSENSITIVE
//Pattern.MULTILINE
//Pattern.DOTALL


