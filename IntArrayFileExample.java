import java.io.*;
import java.util.Scanner;
import javafx.stage.FileChooser;

public class IntArrayFileExample {
    public static void main(String[] args) {
        // int[] numbers = {10, 20, 30, 40, 50};
//         String filename = "numbers.dat";
// 
//         // Write array to file
//         try (DataOutputStream out = new DataOutputStream(new FileOutputStream(filename))) {
//             out.writeInt(numbers.length); // store array length first
//             for (int num : numbers) {
//                 out.writeInt(num);
//             }
//             System.out.println("Array written to file: " + filename);
//         } catch (IOException e) {
//             e.printStackTrace();
//         }
        
       //  Scanner scanner = new Scanner(System.in);
//         System.out.println("Enter the file name: ");
//         String newFilename = scanner.nextLine();
         FileChooser fileChooser = new FileChooser();
          fileChooser.setTitle("Open Resource File");
          fileChooser.getExtensionFilters().addAll(
                  new ExtensionFilter("Text Files", "*.txt"),
                  new ExtensionFilter("Image Files", "*.png", "*.jpg", "*.gif"),
                  new ExtensionFilter("Audio Files", "*.wav", "*.mp3", "*.aac"),
                  new ExtensionFilter("All Files", "*.*"));
          File selectedFile = fileChooser.showOpenDialog(mainStage);
          if (selectedFile != null) {
             mainStage.display(selectedFile);
          }

        // Read array back from file
        try (DataInputStream in = new DataInputStream(new FileInputStream(selectedFile))) {
            // int length = in.readInt(); // read the length first
//             int[] readNumbers = new int[length];
//             for (int i = 0; i < length; i++) {
//                 readNumbers[i] = in.readInt();
//             }

           //  System.out.print("Array read from file: ");
//             for (int num : readNumbers) {
//                 System.out.print(num + " ");
//             }
            System.out.println("File you chose has a name: ", selectedFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}