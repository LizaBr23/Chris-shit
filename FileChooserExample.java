import javax.swing.*;
import java.awt.event.*;
import java.io.File;

public class FileChooserExample {

    public static void main(String[] args) {
        // Create the frame (window)
        JFrame frame = new JFrame("File Chooser Example");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Create a button
        JButton button = new JButton("Choose File");
        button.setBounds(130, 60, 120, 30);
        frame.add(button);

        // Create a label to show the chosen file
        JLabel label = new JLabel("No file selected");
        label.setBounds(50, 110, 300, 30);
        frame.add(label);

        // Button action: open file chooser
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                int result = fileChooser.showOpenDialog(frame);

                if (result == JFileChooser.APPROVE_OPTION) {
                    File selectedFile = fileChooser.getSelectedFile();
                    label.setText("Selected: " + selectedFile.getName());
                
                } else {
                    label.setText("No file selected");
                }
            }
        });

        frame.setVisible(true);
    }
}