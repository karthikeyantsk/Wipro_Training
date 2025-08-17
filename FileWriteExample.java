import java.io.FileWriter;
import java.io.IOException;

public class FileWriteExample {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\harin\\OneDrive\\Documents\\op\\master.txt"; // File name or full path
        String content = "VALLTHUKKAL DA punda mane, nee saathista.";

        try {
            FileWriter writer = new FileWriter(filePath); // 'false' by default - overwrites
            writer.write(content); // Writing content
            writer.close(); // Closing the writer to save changes
            System.out.println("File written successfully.");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file.");
            e.printStackTrace();
        }
    }
}
