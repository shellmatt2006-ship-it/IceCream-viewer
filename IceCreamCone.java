//Ice cream component

import javax.swing.*;
import java.awt.*;

public class IceCreamCone extends JComponent {
    //cone string and color
    private String Cone;
    private Color conecolor;
    //Flavor string and color;
    private String Flavor;
    private Color FlavorColor;
    //draws initial Icecream cone
    public IceCreamCone(String Con, String flav){
        this.Cone = Con;
        this.Flavor = flav;
        if(Cone.equals("Waffel")){
            conecolor = new Color(253, 140, 3);
        } else if (Cone.equals("Sugar")) {
            conecolor = new Color(241, 216, 177);
        }

        if(Flavor.equals("Chocolate")){
            FlavorColor = Color.black;
        }
        else{
            FlavorColor = new Color(241, 174, 121);
        }
    }

    //sets/updates cone color
    public void setCone(String cone) {
        if ("Waffel".equals(cone)) {
            conecolor = new Color(253, 140, 3);
        } else if ("Sugar".equals(cone)) {
            conecolor = new Color(241, 216, 177);
        }

        repaint();
    }
    //sets/updates flavor color
    public void setFlavor(String Flavor){
        if ("Chocolate".equals(Flavor)) {
            FlavorColor = Color.black;
        } else if ("Coffee".equals(Flavor)) {
            FlavorColor = new Color(241, 174, 121);
        }

        repaint();
    }

    //draws IceCream
    public void paintComponent(Graphics G){
        G.setColor(FlavorColor);
        G.fillOval(60, 10, 80, 80);
        int[] x = {50, 150, 100};
        int[] y = {50, 50, 150};

        G.setColor(conecolor);
        G.fillPolygon(x, y, 3);
    }
    //sets preferred dimension
    public Dimension getPreferredSize() {
        return new Dimension(200, 200);
    }
}
