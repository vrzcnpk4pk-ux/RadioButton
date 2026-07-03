import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RadioButtonDemo extends JFrame implements ActionListener
{
    JRadioButton bird, cat, dog, rabbit, pig;
    JLabel picture;

    public RadioButtonDemo()
    {
        setTitle("RadioButtonDemo");
        setSize(600,350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        bird = new JRadioButton("Bird");
        cat = new JRadioButton("Cat");
        dog = new JRadioButton("Dog");
        rabbit = new JRadioButton("Rabbit");
        pig = new JRadioButton("Pig");

        ButtonGroup pets = new ButtonGroup();
        pets.add(bird);
        pets.add(cat);
        pets.add(dog);
        pets.add(rabbit);
        pets.add(pig);

        bird.addActionListener(this);
        cat.addActionListener(this);
        dog.addActionListener(this);
        rabbit.addActionListener(this);
        pig.addActionListener(this);

        add(bird);
        add(cat);
        add(dog);
        add(rabbit);
        add(pig);

        picture = new JLabel();
        add(picture);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        if(bird.isSelected())
        {
            picture.setIcon(new ImageIcon("images/bird.jpg"));
            JOptionPane.showMessageDialog(this,"You selected Bird");
        }

        if(cat.isSelected())
        {
            picture.setIcon(new ImageIcon("images/cat.jpg"));
            JOptionPane.showMessageDialog(this,"You selected Cat");
        }

        if(dog.isSelected())
        {
            picture.setIcon(new ImageIcon("images/dog.jpg"));
            JOptionPane.showMessageDialog(this,"You selected Dog");
        }

        if(rabbit.isSelected())
        {
            picture.setIcon(new ImageIcon("images/rabbit.jpg"));
            JOptionPane.showMessageDialog(this,"You selected Rabbit");
        }

        if(pig.isSelected())
        {
            picture.setIcon(new ImageIcon("images/pig.jpg"));
            JOptionPane.showMessageDialog(this,"You selected Pig");
        }
    }

    public static void main(String[] args)
    {
        new RadioButtonDemo();
    }
}