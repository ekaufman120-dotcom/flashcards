import java.io.*;
//import java.security.Policy.Parameters;
import java.util.*;

public class FlashCard
{
    public static void main(String[] args) throws IOException 
    {
        // Create your map, you can assume it will always be <String, String>
        HashMap<String, String> map = new HashMap<>();
        // Set up file reading
        Scanner info = new Scanner(new FileReader("data/numbers.txt"));
        // delimiters are # signs, line feeds,carriage returns
        info.useDelimiter("[#\\n\\r]");  
        
        while(info.hasNext())
        {
            map.put(info.next(),info.next());
        }
        
        info.close();
        /*
        // TEMPLATE CODE

        // get information about the first key and value, 
        //which are the meanings of each <key, value> pair
        String keyInfo = "replace this with the appropriate method call";
        String valueInfo = "replace this with the appropriate method call";
        info.nextLine();

        
        String key;
        String value;

        boolean done = false;
        //replace false with the appropriate method call
        while (!done)   // Reads the key/value pairs from the file and puts them into the map   
        {
            key = "replace this with the appropriate method call";  
            value = "replace this with the appropriate method call";
            info.nextLine();
            
            //Add the <key, value> pair to the map
            
        }*/

        Scanner input = new Scanner(System.in);
        String choice = null;
        // Menu
        while(true)
        {
            System.out.println("------------------------------------");
            System.out.println("MAIN MENU");
            System.out.println("1: Practice");
            System.out.println("2: Quiz me!");
            System.out.println("3: Quit");
            choice = input.nextLine();
            while(true)
            {
                if(choice.equals("1")||choice.equalsIgnoreCase("practice"))
                {
                    practice(input, map);
                    break;
                }
                else if(choice.equals("2")||choice.equalsIgnoreCase("quiz")||choice.equalsIgnoreCase("quiz me")||choice.equalsIgnoreCase("quiz me!"))
                {
                    quiz(input, map);
                    break;
                }
                else if(choice.equals("3")||choice.equalsIgnoreCase("quit"))
                {
                    input.close();
                    System.exit(0);
                }
                else
                {
                    System.out.println("Invalid answer.");
                    choice = input.nextLine();
                }
            }
        }
    }

    public static void practice(Scanner input, HashMap<String, String> map)
    {
        clear();
    }

    public static void quiz(Scanner input, HashMap<String, String> map)
    {
        clear();
    }

    public static void clear()
    {
        System.out.print("\033[H\033[2J");
    }
} 
