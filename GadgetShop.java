import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class GadgetShop extends JFrame implements ActionListener {

    private ArrayList<Gadget> gadgets = new ArrayList<>();

    private JTextField modelField, priceField, weightField, sizeField;
    private JTextField creditField, memoryField;
    private JTextField numberField, durationField, downloadField, displayField;

    private JTextArea displayArea;

    public GadgetShop() {
        setTitle("Gadget Shop");
        setSize(600, 600);
        setLayout(new FlowLayout());

        modelField = new JTextField(10);
        priceField = new JTextField(10);
        weightField = new JTextField(10);
        sizeField = new JTextField(10);
        creditField = new JTextField(10);
        memoryField = new JTextField(10);
        numberField = new JTextField(10);
        durationField = new JTextField(10);
        downloadField = new JTextField(10);
        displayField = new JTextField(10);

        add(new JLabel("Model")); add(modelField);
        add(new JLabel("Price")); add(priceField);
        add(new JLabel("Weight")); add(weightField);
        add(new JLabel("Size")); add(sizeField);
        add(new JLabel("Credit")); add(creditField);
        add(new JLabel("Memory")); add(memoryField);
        add(new JLabel("Phone")); add(numberField);
        add(new JLabel("Duration")); add(durationField);
        add(new JLabel("Download Size")); add(downloadField);
        add(new JLabel("Display Index")); add(displayField);

        String[] buttons = {"Add Mobile", "Add MP3", "Display All", "Make Call", "Download Music", "Clear"};

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.addActionListener(this);
            add(btn);
        }

        displayArea = new JTextArea(15, 40);
        add(new JScrollPane(displayArea));

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            String command = e.getActionCommand();

            if (command.equals("Add Mobile")) {
                Mobile m = new Mobile(
                        modelField.getText(),
                        Double.parseDouble(priceField.getText()),
                        Integer.parseInt(weightField.getText()),
                        sizeField.getText(),
                        Integer.parseInt(creditField.getText())
                );
                gadgets.add(m);
                displayArea.setText("Mobile added!");

            } else if (command.equals("Add MP3")) {
                MP3 m = new MP3(
                        modelField.getText(),
                        Double.parseDouble(priceField.getText()),
                        Integer.parseInt(weightField.getText()),
                        sizeField.getText(),
                        Integer.parseInt(memoryField.getText())
                );
                gadgets.add(m);
                displayArea.setText("MP3 added!");

            } else if (command.equals("Display All")) {
                String result = "";
                for (int i = 0; i < gadgets.size(); i++) {
                    result += i + ": " + gadgets.get(i).display() + "\n";
                }
                displayArea.setText(result);

            } else if (command.equals("Make Call")) {
                int index = Integer.parseInt(displayField.getText());
                Gadget g = gadgets.get(index);

                if (g instanceof Mobile) {
                    Mobile m = (Mobile) g;
                    String res = m.makeCall(numberField.getText(),
                            Integer.parseInt(durationField.getText()));
                    displayArea.setText(res);
                } else {
                    displayArea.setText("Not a Mobile!");
                }

            } else if (command.equals("Download Music")) {
                int index = Integer.parseInt(displayField.getText());
                Gadget g = gadgets.get(index);

                if (g instanceof MP3) {
                    MP3 m = (MP3) g;
                    String res = m.downloadMusic(
                            Integer.parseInt(downloadField.getText()));
                    displayArea.setText(res);
                } else {
                    displayArea.setText("Not an MP3!");
                }

            } else if (command.equals("Clear")) {
                displayArea.setText("");
            }

        } catch (Exception ex) {
            displayArea.setText("Error: Invalid input!");
        }
    }

    public static void main(String[] args) {
        new GadgetShop();
    }
}