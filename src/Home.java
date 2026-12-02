import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;

public class Home {
    import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;

    // Starter Code for TextEditorApp
// chales 10/2025
//
    public class FindAndReplace {
        private JFrame frame; // mainframe
        private JTextField smallTextRegion; //the typable area
        private JTextArea textArea; // the area that displays the airport and city

        public FindAndReplace() {
            frame = new JFrame("Find and Replace Application");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(600, 400);
            textArea = new JTextArea(); //makes the area where airports are shown


            JPanel panel = new JPanel(new BorderLayout()); //this adds the panel on the bottom with buttons
            // uncomment the two lines bellow and comment the third line to have textarea scroll
            JScrollPane scrollPane = new JScrollPane(textArea); //this makes the airport area scrollable
            panel.add(scrollPane, BorderLayout.CENTER);
            //panel.add(scrollPane, BorderLayout.CENTER);


            JPanel controlPanel = new JPanel(new FlowLayout());
            frame.add(panel, BorderLayout.CENTER); // add the panel with text area to frame
            frame.add(controlPanel, BorderLayout.SOUTH); // add the typable region panel to the frame

            smallTextRegion = new JTextField(20);




            //make buttons
            JButton submitButton = new JButton("Submit");
            JButton resetButton = new JButton("Reset");
            JButton extractLink = new JButton("Find Airport");
            JLabel instructionLabel = new JLabel("Put link in text box");

            //this made buttons on screen and adds the action listener on the buttons that are waiting for a command
            controlPanel.add(smallTextRegion);
            submitButton.addActionListener(new ButtonClickListener());
            resetButton.addActionListener(new ButtonClickListener());
            extractLink.addActionListener(new ButtonClickListener());
            controlPanel.add(submitButton);
            controlPanel.add(resetButton);
            controlPanel.add(extractLink);
            controlPanel.add(instructionLabel);

            frame.setVisible(true);

        }

        // this listens to the command (button) and the city in the typed area to spit out the correct information
        private class ButtonClickListener implements ActionListener {
            public void actionPerformed(ActionEvent e) {
                String command = e.getActionCommand();
                String links = smallTextRegion.getText();
                if(command.equals("Submit")){
                    textArea.append(links);
                }
                if(command.equals("Reset")){
                    smallTextRegion.setText("");
                    textArea.setText("");
                }
                if(command.equals("links")){

                    try {
                        System.out.println();
                        System.out.print("hello \n");
                        URL url = new URL(links);

                        URLConnection urlc = url.openConnection();

                        urlc.setRequestProperty("User-Agent", "Mozilla 5.0 (Windows; U; " + "Windows NT 5.1; en-US; rv:1.8.0.11) ");


                        BufferedReader reader = new BufferedReader(
                                new InputStreamReader(urlc.getInputStream())
                        );


                        String line;
                        int x = 0;
                        System.out.println(reader);
                        while ((line = reader.readLine()) != null) {
                            int startIndex = line.indexOf("href="); //reads the href which has the link rather than https
                            while (startIndex != -1) {
                                int firstQuote = line.indexOf('"', startIndex); //reads the quotation at the beginning of the other links
                                int secondQuote = line.indexOf('"', firstQuote + 1); //reads the last quotation and goes to the index of first quote
                                if (firstQuote != -1 && secondQuote != -1) { //completes all the incomplete URLs
                                    String link = line.substring(firstQuote + 1, secondQuote);
                                    x++; //counts the amount of links printed
                                }
                                startIndex = line.indexOf("href=", secondQuote + 1);

                            }

                        }
                        reader.close();
                        System.out.println(x);
                    } catch (Exception ex) {
                        System.out.println(ex);
                    }
                }

            }
        }


        public static void main(String[] args) {
            FindAndReplace app = new FindAndReplace();
        }
    }
}
