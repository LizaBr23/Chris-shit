import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ButtonMessageApp {
    public static void main(String[] args) {
        // Create the main window (frame)
        JFrame frame = new JFrame("Button Message App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new BorderLayout());

        // Create a text area (for showing messages)
        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);  // user can’t type in it
        frame.add(new JScrollPane(textArea), BorderLayout.CENTER);

        // Create a button
         JButton buttonNorth = new JButton("North");
        frame.add(buttonNorth, BorderLayout.NORTH);
        
         JButton buttonWest = new JButton("West");
        frame.add(buttonWest, BorderLayout.WEST);
        
         JButton buttonEast = new JButton("East");
        frame.add(buttonEast, BorderLayout.EAST);
        
        JButton buttonSouth = new JButton("South");
        frame.add(buttonSouth, BorderLayout.SOUTH);

        // Add an action listener to the button
        buttonNorth.addActionListener(new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent e) {
               textArea.append("You pressed north!\n");
               // long seconds = System.currentTimeMillis() / 1000l;
//                textArea.append("Pressed at (epoch seconds): " + seconds + "\n");
                  LocalTime time = LocalTime.now();
                 DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
                 String formattedTime = time.format(formatter);
         
                 textArea.append("Pressed at: " + formattedTime + "\n");

           }
       });
       
       buttonWest.addActionListener(new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent e) {
               textArea.append("You pressed west!\n");
               LocalTime time = LocalTime.now();
              DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
              String formattedTime = time.format(formatter);
      
              textArea.append("Pressed at: " + formattedTime + "\n");
           }
       });
       
       buttonEast.addActionListener(new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent e) {
               textArea.append("You pressed east!\n");
              LocalTime time = LocalTime.now();
              DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
              String formattedTime = time.format(formatter);
      
              textArea.append("Pressed at: " + formattedTime + "\n");
           }
       });
       
       buttonSouth.addActionListener(new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent e) {
               textArea.append("You pressed south!\n");
               LocalTime time = LocalTime.now();
              DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
              String formattedTime = time.format(formatter);
      
              textArea.append("Pressed at: " + formattedTime + "\n");
           }
       });

        // Add an action listener to the button
      //  button.addActionListener(new ButtonPress1());

        // Make the window visible
        frame.setVisible(true);

        System.out.println("End of Main method");
    }
}

// class ButtonPress1 implements ActionListener
// {
//     @Override
//     public void actionPerformed(ActionEvent e) {
//         System.out.println("button pressed!!");
//     }
// }