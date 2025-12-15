import java.util.regex.*;

public class Main10{
    public static void main(String[] args){
        String text ="""
            START
            welcome
            to
            java
            programming
            by
            raju
            sir
            END
        """;
        String re = "START(.*?)END";
        Pattern pattern = Pattern.compile(re,Pattern.DOTALL);
        Matcher matcher = pattern.matcher(text);
        if(matcher.find()){
            System.out.println("Text Extracted ");
            System.out.println(matcher.group(1).trim());
        }
        
    }
}


// . matches any character except newline

//lookingAt() --> checks if the begining of the text matches the pattern


