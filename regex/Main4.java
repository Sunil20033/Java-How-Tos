import java.util.regex.*;

public class Main4{
    public static void main(String[] args){
        Pattern pat = Pattern.compile("Java",Pattern.CASE_INSENSITIVE);

        Matcher matchobj = pat.matcher("I am in java class");

        if (matchobj.find()){
            System.out.println("Pattern available at "+matchobj.start());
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


