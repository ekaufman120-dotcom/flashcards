import java.io.*;
import java.lang.reflect.Array;
//import java.security.Policy.Parameters;
import java.util.*;

public class FlashCard
{
    //edit to change file being used
    public static String fileAddress = "data/numbers.txt";

    public static void main(String[] args) throws IOException 
    {
        // Create your map, you can assume it will always be <String, String>
        HashMap<String, String> map = new HashMap<>();
        // Set up file reading
        Scanner info = null;
        try{
            info = new Scanner(new FileReader(fileAddress));
        }
        catch(FileNotFoundException e){
            System.out.println("File does not exist, edit the file address in the code.");
            System.exit(0);
        }
        // delimiters are # signs, line feeds,carriage returns
        info.useDelimiter("[#\\r\\n]+");  //Line edited by copilot, the original base code doesn't work on Windows.
        try{
            info.next();
            info.next();
        }
        catch(Exception e){
            System.out.println("Warning: This file contains no header. Please add one by file editing.");
            System.exit(0);
        }
        while(info.hasNext())
        {
            try{
                map.put(info.next(),info.next());
            }
            catch(Exception e)
            {
                System.out.println("Incomplete key-value pair, fix it by manually editing the file.");
                System.exit(0);
            }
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
        //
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
        System.out.println("Let's practice! You enter a value, and I'll tell you the result. Type \"quit\" to exit.");
        while(true)
        {
            System.out.print("Enter a value: ");
            String userInput = input.nextLine();
            if(userInput.equalsIgnoreCase("quit"))
                break;
            else if(map.containsKey(userInput))
            {
                System.out.println("The result for \""+userInput+"\" is \""+map.get(userInput)+"\".");
            }
            else
            {
                System.out.println("No information available.");
                System.out.println("Would you like to add information for it? (Y/N)");
                String yn = input.nextLine();
                if(yn.equalsIgnoreCase("y")||yn.equalsIgnoreCase("yes"))
                {
                    System.out.println("What should be the result for \""+userInput+"\"?: ");
                    String value = input.nextLine();
                    try{
                        FileWriter writer = new FileWriter(fileAddress, true);
                        BufferedWriter writer2 = new BufferedWriter(writer);
                        writer2.write("\n"+userInput+"#"+value);
                        writer2.close();
                    }
                    catch(Exception e)
                    {
                        System.out.println("Failed to add flashcard, it will disappear if restarting the program. "+e.getMessage());
                    }
                    map.put(userInput,value);
                }
                else if(yn.equalsIgnoreCase("n")||yn.equalsIgnoreCase("no"))
                {
                    System.out.println("Okay.");
                }
                else
                    System.out.println("That's not one of the options, so I'll take that as a no.");
            }
        }
        clear();
    }

    public static void quiz(Scanner input, HashMap<String, String> map)
    {
        if(map.size()==0)
        {
            System.out.println("You don't have any flashcards! Make some in the practice tab.");
            try{
                Thread.sleep(1500);
            }catch(Exception e){}
            clear();
            return;
        }
        clear();
        System.out.println("Quiz time! I'll ask you a certain number of questions, then tell you how many you got right!");
        System.out.println("How many questions would you like? (0 exits to the main menu): ");
        int questionAmount = -1;
        while(questionAmount<1)
        {
            try{
                questionAmount = Integer.parseInt(input.nextLine());
                if(questionAmount<0)
                {
                    System.out.println("Can't ask a negative number of questions, try again: ");
                }
                else if(questionAmount==0)
                {
                    System.out.println("Oh, ok. Bye then.");
                    try{
                        Thread.sleep(1500);
                    }catch(Exception e){}
                    clear();
                    return;
                }
                else if(questionAmount>map.size())
                {
                    questionAmount=-1;
                    System.out.println("Too many questions! Try something less than "+ (map.size()+1)+":");
                }
            }
            catch(Exception e)
            {
                System.out.println("That's not a number, try again: ");
            }
        }
        Object[] allKeys = map.keySet().toArray();
        ArrayList<Object> unusedKeys = new ArrayList<>();
        for(Object i:allKeys)
            unusedKeys.add(i);
        ArrayList<Object> questionKeys = new ArrayList<>();
        while(questionKeys.size()<questionAmount)
        {
            int random = (int) (Math.random()*unusedKeys.size());
            questionKeys.add(unusedKeys.remove(random));
        }
        int correctAnswers = 0;
        for(Object i:questionKeys)
        {
            System.out.println("What is the other value for "+i+"?");
            String answer = input.nextLine();
            if(answer.equalsIgnoreCase(map.get(i)))
                correctAnswers++;
            System.out.println("Okay, next one!");
        }
        System.out.println("You got a "+(correctAnswers*100/(double)questionAmount)+"%.");
        try{
            Thread.sleep(1500);
        }catch(Exception e){}
        clear();
    }

    public static void clear()
    {
        System.out.print("\033[H\033[2J");
    }
} 
