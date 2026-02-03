import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ButtonMessageAppMouse {
    public static void main(String[] args) {
        // Create the main window (frame)
        JFrame frame = new JFrame("Button Message App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new BorderLayout());

        // Create a text area (for showing messages)
        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        frame.add(new JScrollPane(textArea), BorderLayout.CENTER);

        // Create buttons
       JButton buttonNorth = new JButton("North");
        frame.add(buttonNorth, BorderLayout.NORTH);
        
         JButton buttonWest = new JButton("West");
        frame.add(buttonWest, BorderLayout.WEST);
        
         JButton buttonEast = new JButton("East");
        frame.add(buttonEast, BorderLayout.EAST);
        
        JButton buttonSouth = new JButton("South");
        frame.add(buttonSouth, BorderLayout.SOUTH);

        // Reusable method for button action
        
        ActionListener buttonAction = new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                 JButton source = (JButton) e.getSource(); 
                 textArea.append("You pressed " + source.getText().toLowerCase() + "!\n");
         
                 LocalTime time = LocalTime.now(); 
                 DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
                 String formattedTime = time.format(formatter);
         
                 textArea.append("Pressed at: " + formattedTime + "\n");
             }
         };

        // Add the same ActionListener to all buttons
        buttonNorth.addActionListener(buttonAction);
        buttonWest.addActionListener(buttonAction);
        buttonEast.addActionListener(buttonAction);
        buttonSouth.addActionListener(buttonAction);

        // Reusable method for hover behavior
        MouseAdapter hoverListener = new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                JButton source = (JButton) e.getSource();
                textArea.append("Mouse entered " + source.getText() + " button!\n");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                JButton source = (JButton) e.getSource();
                textArea.append("Mouse exited " + source.getText() + " button!\n");
            }
        };

        // Add mouse listener to all buttons
        buttonNorth.addMouseListener(hoverListener);
        buttonWest.addMouseListener(hoverListener);
        buttonEast.addMouseListener(hoverListener);
        buttonSouth.addMouseListener(hoverListener);

        // Show window
        frame.setVisible(true);
        System.out.println("End of Main method");
    }
}
