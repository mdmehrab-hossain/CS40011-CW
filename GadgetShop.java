import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class GadgetShop {
    private ArrayList<Gadget> gadgets = new ArrayList<>();

    public GadgetShop() {
        JFrame frame = new JFrame("Gadget Shop");
        frame.setSize(400, 400);
        frame.setLayout(new FlowLayout());

        JTextField modelField = new JTextField(10);
        JTextField priceField = new JTextField(10);
        JTextField weightField = new JTextField(10);
        JTextField sizeField = new JTextField(10);
        JTextField extraField = new JTextField(10);

        JButton addMobile = new JButton("Add Mobile");
        JButton addMP3 = new JButton("Add MP3");
        JButton display = new JButton("Display All");

        JTextArea output = new JTextArea(10, 30);

        frame.add(new JLabel("Model")); frame.add(modelField);
        frame.add(new JLabel("Price")); frame.add(priceField);
        frame.add(new JLabel("Weight")); frame.add(weightField);
        frame.add(new JLabel("Size")); frame.add(sizeField);
        frame.add(new JLabel("Credit/Memory")); frame.add(extraField);

        frame.add(addMobile);
        frame.add(addMP3);
        frame.add(display);
        frame.add(output);

        addMobile.addActionListener(e -> {
            Mobile m = new Mobile(
                    modelField.getText(),
                    Double.parseDouble(priceField.getText()),
                    Integer.parseInt(weightField.getText()),
                    sizeField.getText(),
                    Integer.parseInt(extraField.getText())
            );
            gadgets.add(m);
            output.setText("Mobile added\n");
        });

        addMP3.addActionListener(e -> {
            MP3 p = new MP3(
                    modelField.getText(),
                    Double.parseDouble(priceField.getText()),
                    Integer.parseInt(weightField.getText()),
                    sizeField.getText(),
                    Integer.parseInt(extraField.getText())
            );
            gadgets.add(p);
            output.setText("MP3 added\n");
        });

        display.addActionListener(e -> {
            output.setText("");
            for (Gadget g : gadgets) {
                output.append(g.getModel() + "\n");
            }
        });

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new GadgetShop();
    }
}
