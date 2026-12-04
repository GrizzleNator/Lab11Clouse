import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
public class lab11Clouse {
    public static ArrayList<String> list = new ArrayList <String>();
    static void main() {
        boolean done = false;
        String userInput = "";
        Scanner scan = new Scanner(System.in);
        list.addAll(Arrays.asList("Toby", "Josiah", "Colton", "Jack", "Lucas", "Owen", "Ryan", "Mathew", "Caleb", "Zach"));
        System.out.println("Welcome to list maker!!");
        System.out.println("\n   Current List");
        printMethod();
        do{
            System.out.println("Choose an option from the menu:");
            System.out.println("A - Add an item to the list");
            System.out.println("D - Delete an item from the list");
            System.out.println("P - Print the list");
            System.out.println("Q - Quit program");
            userInput = InputHelper.getRegExString(scan, "Choose your option", "[AaDdPpQq]");
            if(userInput.equalsIgnoreCase("a")){
                addMethod(InputHelper.getNonZeroLenString(scan, "Enter what you want added"));
            }
            if(userInput.equalsIgnoreCase("d")){
                deleteMethod(InputHelper. getRangedInt(scan, "Enter the index of what you want deleted", 0, list.size()-1));
            }
            if(userInput.equalsIgnoreCase("p")){
                printMethod();
            }
            if(userInput.equalsIgnoreCase("q")){
                done = quitMethod(InputHelper.getYNConfirm(scan, "Do you want to continue? (Y/N)"));
            }

        }while(!done);

    }
    public static void addMethod(String userInput){
        list.add(userInput);
    }
    public static void deleteMethod(int userInput){
        list.remove(userInput);
    }
    public static void printMethod(){
        for(int i = 0; i < list.size(); i++) {
            System.out.println( i + " - " + list.get(i));
        }
    }
    public static boolean quitMethod(boolean YN){
        if(YN == true){
            return false;
        }
        else{
            return true;
        }
    }
}
