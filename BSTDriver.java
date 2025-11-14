// importing exepction libraries and file reader libraries for the driver
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;






public class BSTDriver
{

    public static void main(String[] args) 
    {   
        String result = "";
        
        // various pathways to different text files in my computer
        String californiaPath = "C:\\Users\\amyjr\\OneDrive\\Desktop\\Java project 130\\Test-Files\\california.txt";
        String halloweenPath = "C:\\Users\\amyjr\\OneDrive\\Desktop\\Java project 130\\Test-Files\\halloween calories.txt";
        String potterPath = "C:\\Users\\amyjr\\OneDrive\\Desktop\\Java project 130\\Test-Files\\harry potter.txt";
        String pokemonPath = "C:\\Users\\amyjr\\OneDrive\\Desktop\\Java project 130\\Test-Files\\pokemon.txt";
        String programmingPath = "C:\\Users\\amyjr\\OneDrive\\Desktop\\Java project 130\\Test-Files\\programming.txt";
        String softDrinksPath = "C:\\Users\\amyjr\\OneDrive\\Desktop\\Java project 130\\Test-Files\\soft drinks.txt";
        
        // testing for list with one item
        BST tree1 = new BST();

        // about test
        result = tree1.about();
        System.out.println(result);
        
        // build
        KeyValue value = new KeyValue();
        value.key = "1";
        value.value= "test";
        tree1.add(value);

        // infix test
        result = tree1.toInfix();
        System.out.println(result);

        // ascii test
        result = tree1.toASCII();
        System.out.println(result);

        // add test
        KeyValue value1 = new KeyValue();
        value1.key = "2";
        value1.value = "try again";
        tree1.add(value1);

        // infix test again
        result = tree1.toInfix();
        System.out.println(result);

        // ascii test again
        result = tree1.toASCII();
        System.out.println(result);
        


       
        // testing for a list with no items
        BST tree0 = new BST();

        // about test
        result = tree0.about();
        System.out.println(result);

        // build, empty tree so nothing is added
        System.out.println("Empty tree is built, testing print");

        // infix test
        result = tree0.toInfix();
        System.out.println(result);

        // ascii test
        result = tree0.toASCII();
        System.out.println(result);

        // add test
        KeyValue value2 = new KeyValue();
        value2.key = "3";
        value2.value= "testing";
        tree0.add(value2);
        System.out.println(result);

        // infix test again
        result = tree0.toInfix();
        System.out.println(result);

        // ascii test again
        result = tree0.toASCII();
        System.out.println(result);



        // testing for a list with read tile items
        BST tree3 = new BST();

        // about test
        result = tree3.about();
        System.out.println(result);

        // build using buffered reader and file reader to open files
        try(BufferedReader reader = new BufferedReader(new FileReader(halloweenPath)))
        {
            // using file reader to read lines to list
            while ((result = reader.readLine()) != null)
            {
                // create new variable
                KeyValue holder = new KeyValue();

                // assign character to signal split
                String regex = "[:]";

                // split the text
                String[] arr = result.split(regex);

                // put each half into appropriate value and key variables
                if (arr.length == 2)
                {
                    holder.key = arr[0].trim(); // take off the extra white space on front/back
                    holder.value = arr[1].trim();
                }
                else
                {
                    System.out.println("Error: invalid Node construction");
                    holder.key = null;
                    holder.value = null;
                }
                
                tree3.add(holder);
            }

        }
        catch(FileNotFoundException e)  // If file is not found catch
        {
            System.out.println("Could not locate file");
        }
        catch(IOException e)    // any other error catch
        {
            System.out.println("Oops! Something went wrong :(");
        }

        // infix test
        result = tree3.toInfix();
        System.out.println(result);

        // ascii test
        result = tree3.toASCII();
        System.out.println(result);

        // add test
        KeyValue value3 = new KeyValue();
        value3.key = "4";
        value3.value= "last test";
        tree3.add(value3);

        // infix test again
        result = tree3.toInfix();
        System.out.println(result);

        // ascii test again
        result = tree3.toASCII();
        System.out.println(result);
    }
}