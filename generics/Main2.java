class Utils{
    public static <C> void printArray(C[] array){
        for(C element : array){
            System.out.println(element);
        }
    }
}

public class Main2{
    public static void main(String[] args){
        Integer[] crIdsArray = {101,102,103,104};
        String[] courseArray = {"python","java","javascript","react"};

        Utils.printArray(crIdsArray);
        Utils.printArray(courseArray);

    }
}
