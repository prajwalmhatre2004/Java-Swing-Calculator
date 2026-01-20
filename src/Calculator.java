import java.awt.*;   //colors , layouts ,  fonts
import java.awt.event.*;  // button click ke liye
import java.util.Arrays; //Arrays.as List() use karne ke liye
import javax.swing.*;   // JFrame , Jbutton . JLabel etc ke liye
import javax.swing.border.LineBorder;  // button ke border ke liye

public class Calculator {    //class start
    int boardWidth = 360;
    int boardHeight = 540;

    Color customLightGray = new Color(212, 212, 210);   //sabka color form
    Color customDarkGray = new Color(80, 80, 80);
    Color customBlack = new Color(28, 28, 28);
    Color customOrange = new Color(255, 149, 0);


    // (String) Kyuki button ke upar jo likha hota hai wo TEXT hota hai
    String[] buttonValues = {
            "AC", "*/-", "%", "+",
            "7", "8", "9", "x",
            "4", "5", "6", "÷",
            "1", "2", "3", "-",
            "0", ".", "√", "="
    };
    String[] rightSymbols = { "+", "x", "-", "÷", "=" };   //Special Button Categories
    String[] topSymbols = { "AC", "+/-", "%", };


    //J ka matlab = Java Swing components
    JFrame frame = new JFrame("Calculator");   //JFrame = Main window
    JLabel displayLabel = new JLabel();               //calculator display ke liye start from 54
    JPanel displayPanel = new JPanel();   //Display & buttons ko hold karta
    JPanel buttonsPanel = new JPanel();

    // A+B, A-B , A*B , A/B
    String A = "0";        //First number , jo user pehle enter karta hai 
                            //Calculator start hote hi display 0 hota hai
                            //A ko String isliye banaya kyunki:
                            //Display se value String form me milti hai
                            //getText() String return karta hai
    String Operator = null;  //User ne kaunsa operation choose kiya (+ , - , x )
    String B = null;   //Operator ke baad jo number enter hota hai

    Calculator() {   // Ye constructor hai   //Constructor ek special method hota hai jo object banate hi 
                                             // automatically run hota hai
        // frame.setVisible(true);   
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);  //Window ko screen ke center me open karta hai
        frame.setResizable(false);  //User window ka size change nahi kar sakta
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //Jab user ❌ window band kare:
                                                                //Program poori tarah band ho 
        frame.setLayout(new BorderLayout());  //Components ko position dene ka system

        displayLabel.setBackground(customBlack);
        displayLabel.setForeground(Color.white);
        displayLabel.setFont(new Font("Arial", Font.PLAIN, 80));
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setText("0");
        displayLabel.setOpaque(true);

        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);
        frame.add(displayPanel, BorderLayout.NORTH);

        buttonsPanel.setLayout(new GridLayout(5, 4));
        buttonsPanel.setBackground(customBlack);
        frame.add(buttonsPanel);

        for (int i = 0; i < buttonValues.length; i++) {
            JButton button = new JButton();
            String buttonValue = buttonValues[i];
            button.setFont(new Font("Arial", Font.PLAIN, 30));
            button.setText(buttonValue);
            button.setFocusable(false);
            button.setBorder(new LineBorder(customBlack));

            if (Arrays.asList(topSymbols).contains(buttonValue)) {
                button.setBackground(customLightGray);
                button.setForeground(customBlack);

            }

            else if (Arrays.asList(rightSymbols).contains(buttonValue)) {
                button.setBackground(customOrange);
                button.setForeground(Color.white);
            } else {
                button.setBackground(customDarkGray);
                button.setForeground(Color.white);
            }
            buttonsPanel.add(button);
            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    String buttonValue = button.getText();
                    if (Arrays.asList(rightSymbols).contains(buttonValue)) {
                        if (buttonValue == "=") {
                            if (A != null) {
                                B = displayLabel.getText();
                                double numA = Double.parseDouble(A);
                                double numB = Double.parseDouble(B);

                                if (Operator == "+") {
                                    displayLabel.setText(removeZeroDecimal(numA + numB));
                                } else if (Operator == "-") {
                                    displayLabel.setText(removeZeroDecimal(numA - numB));
                                } else if (Operator == "x") {
                                    displayLabel.setText(removeZeroDecimal(numA * numB));
                                } else if (Operator == "÷") {
                                    if (numB != 0) {
                                        displayLabel.setText(removeZeroDecimal(numA / numB));

                                    }
                                }
                            }

                        } else if ("+-x÷".contains(buttonValue)) {
                            A = displayLabel.getText();
                            displayLabel.setText("0");
                            B = "0";
                        }
                        Operator = buttonValue;

                    } else if (Arrays.asList(topSymbols).contains(buttonValue)) {
                        if (buttonValue.equals("AC")) {
                            clearAll();
                            displayLabel.setText("0");

                        }

                        else if (buttonValue == "+/-") {
                            double numDisplay = Double.parseDouble(displayLabel.getText());
                            numDisplay *= -1;
                            displayLabel.setText(removeZeroDecimal(numDisplay));

                        }

                        else if (buttonValue == "%") {
                            double numDisplay = Double.parseDouble(displayLabel.getText());
                            numDisplay /= 100;
                            displayLabel.setText(removeZeroDecimal(numDisplay));
                        }

                    } else {
                        // digits or .
                        if (buttonValue.equals(".")) {
                            if (!displayLabel.getText().contains(".")) {
                                displayLabel.setText(displayLabel.getText() + ".");
                            }
                        } else if ("0123456789".contains(buttonValue)) {
                            if (displayLabel.getText().equals("0")) {
                                displayLabel.setText(buttonValue);
                            } else {
                                displayLabel.setText(displayLabel.getText() + buttonValue);
                            }
                        }

                    }
                }
            });
            frame.setVisible(true);

        }

    }

    void clearAll() {
        A = "0";
        Operator = null;
        B = null;
        displayLabel.setText("0");
    }

    String removeZeroDecimal(double numDisplay) {
        if (numDisplay % 1 == 0) {
            return Integer.toString((int) numDisplay);
        }
        return Double.toString(numDisplay);
    }

}