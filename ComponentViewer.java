import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ComponentViewer extends JFrame {
    // Creating components I need
    String Flavor = "Chocolate";
    String Cone = "Waffel";
    JPanel panel = new JPanel();
    JPanel panel1 = new JPanel();
    JPanel panel2 = new JPanel();
    JLabel text = new JLabel();
    private IceCreamCone cone1;


    JLabel options = new JLabel(); // cone options label
    // radiobuttons and group for cone types
    JRadioButton Sugar = new JRadioButton();
    JRadioButton Waffel = new JRadioButton();
    ButtonGroup coneType = new ButtonGroup();
    //JMenuBar and menu for flavors
    JMenuBar Flavors = new JMenuBar();
    JMenu menu = new JMenu();

    public ComponentViewer(){
        setLocation(200,200);
        setSize(300,300);
        createComponents();
    }

    public void createComponents(){
        //Top panel
        text = new JLabel("Matt's Ice Cream");
        panel.add(text);
        add(panel, BorderLayout.NORTH);

        //Middle panel
        cone1 = new IceCreamCone(Cone, Flavor);
        panel1 = new JPanel();
        panel1.add(cone1);
        add(panel1);

        //Lowest panel
        panel2 = new JPanel();

        options = new JLabel("Cones:");

        Waffel = new JRadioButton("Waffel");
        Sugar = new JRadioButton("Sugar");
        coneType = new ButtonGroup();
        coneType.add(Waffel);
        coneType.add(Sugar);
        Waffel.setSelected(true);
        ButtonListener listener = new ButtonListener();
        Waffel.addActionListener(listener);
        Sugar.addActionListener(listener);


        //JMenu
        Flavors = new JMenuBar();
        menu = new JMenu("Flavors");
        JMenuItem chocolate = new JMenuItem("Chocolate");
        JMenuItem coffee = new JMenuItem("Coffee");
        menu.add(chocolate);
        menu.add(coffee);

        // creating + adding the menulistener
        ActionListener menuList = new MenuListener();
        chocolate.addActionListener(menuList);
        coffee.addActionListener(menuList);

        Flavors.add(menu);


        // add all to lower panel
        panel2.add(Flavors);

        panel2.add(options);
        panel2.add(Waffel);
        panel2.add(Sugar);
        add(panel2, BorderLayout.SOUTH);

    }
    //action listener for the cone
    class ButtonListener implements ActionListener{
        public void actionPerformed(ActionEvent e) {
            if (Waffel.isSelected()) {
                cone1.setCone("Waffel");
            } else {
                cone1.setCone("Sugar");
            }
            cone1.repaint();
        }
    }

    //Action listener for JMenuBar
    class MenuListener implements ActionListener{
        public void actionPerformed(ActionEvent e) {
            String Flavor = e.getActionCommand();

            cone1.setFlavor(Flavor);
            cone1.repaint();
        }
    }

}
