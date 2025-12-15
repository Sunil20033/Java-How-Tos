import java.util.regex.*;

public class Main8{
    public static void main(String[] args){
        String text = "Hello\nWorld";
        String re = "Hello.*World";
        Pattern pattern = Pattern.compile(re,Pattern.DOTALL);
        Matcher matcher = pattern.matcher(text);
        System.out.println("Match Found "+matcher.find());
    }
}


// . matches any character except newline

//lookingAt() --> checks if the begining of the text matches the pattern


