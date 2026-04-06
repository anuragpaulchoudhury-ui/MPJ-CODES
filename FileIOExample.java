import java.io.*;

public class FileIOExample {
    public static void main(String[] args) {

        FileWriter writer = null;
        FileReader reader = null;

        try {
           
            writer = new FileWriter("a.txt");
            writer.write("messi is the goat\n");
            writer.write("barca on top");
            System.out.println("data written");

            
            writer.close();

            reader = new FileReader("a.txt");
            int ch;

            System.out.println("\nreading data:");

            while ((ch = reader.read()) != -1) {
                System.out.print((char) ch);
            }

            reader.close();

        } 
        catch (FileNotFoundException e) {
            System.out.println("error: file not found.");
            e.printStackTrace();
        } 
        catch (IOException e) {
            System.out.println("error: input/output exception occurred.");
            e.printStackTrace();
        } 
        finally {
            
            try {
                if (writer!=null) {
                    writer.close();
                }
                if (reader!=null) {
                    reader.close();
                }
            } catch (IOException e) {
                System.out.println("error closing the file.");
            }
        }

        System.out.println("\nprogram executed");
    }
}