# IceCream-viewer
Simple ice cream changer

What I made to make the project:
3 files: a main method, a component maker, and a component viewer
Next thing I did was imported all the libraries I needed, as well as create all the panels, labels, Strings, etc for the Component viewer 
Then I created a createComponent method for the ComponentViewer class, as well as the main method.
I used 3 panels for the Frame, one for objects on the top, one for the Ice Cream component, and one for the options of the Ice Cream
For the IceCream, I created a “place holder” to make sure it worked
Tested the frame, It displayed everything the way it was supposed to only when i added get preferred size method to the the component class
Looked that up on stack overflow to give me an example 
I then created an action listener for the Radio buttons I made for the cone of the ice cream
Once I was done with that, I added a string to take the variable in the component of the, as well as a color for the color
Made a setCone for the IceCreamCone component so that it can update the selected cone of the IceCream
I used two different colors(magenta and orange) to test and make sure it worked
Once I had that, I added another string, Flavor, as well as another color for the ice cream itself in the component file 
Next I made an action listener 
Did the same thing as the other one, with if else statements, to set the string, and looked up how to get the strings from the JMenuBar also on Stack overflow
Once I had everything working, I updated all the place holders, such as the colors, to make it look better

How this works:
I Have three files, Main, componentViewer, and IceCreamComponent. 
main:
The main file creates a ComponentViewer, which extends the JFrame class and allows me to see the ice cream.
ComponentViewer:
In the componentViewer, I created 2 strings, so that I can send them to the IceCreamComponent for color assignments
I have many variables from the JFrame class, such as 3 JPanels, JLabels, and JRadiobuttons to create the visuals on the frame. 
I have 2 methods in componentViewer, the componentViewer, which handles the frame and size, and createComponents to handle the specific elements, such as panels, the creation of the component, etc
Then I have two helper classes that both extend the actionlistener interface, that will send over the two strings to the setter methods of the IceCreamComponent class
IceCreamComponent:
IceCreamComponent: creates the initial Ice cream; created two if-else statements, so that hypothetically you could use both flavors/cones to start
Two setter methods; one updates the cone flavor and color, other updates ice cream flavor and color
paintComponent - draws the Ice Cream and cone
getPreferredSize - sets preferred size of the Ice Cream Cone, which i set to 200 x 200
