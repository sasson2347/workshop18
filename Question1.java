import javax.swing.*;
import java.awt.*;
/**
 * Write a description of class Question1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question1 extends JFrame
{
    public Question1(){
        setTitle("Component Selection");
        setSize(700, 700);
        
        JPanel panel = new JPanel();
        panel.setBounds(20, 30, 500, 500);
        panel.setBorder(BorderFactory.createLineBorder(Color.BLUE));
        
        JLabel nameLabel = new JLabel ("Student Name: ");
        nameLabel.setBounds(50, 50, 100, 30);
        JTextField nameField = new JTextField();
        nameField.setBounds(150, 50, 100, 30);
        
        JLabel ageLabel = new JLabel ("Age: ");
        ageLabel.setBounds(50, 80, 100, 30);
        JTextField ageField = new JTextField();
        ageField.setBounds(150, 80, 100, 30);
        
        JLabel phoneLabel = new JLabel ("Phone: ");
        phoneLabel.setBounds(50, 110, 100, 30);
        JTextField phoneField = new JTextField();
        phoneField.setBounds(150, 110, 100, 30);
        
        JLabel deptLabel = new JLabel ("Department: ");
        deptLabel.setBounds(50, 140, 100, 30);
        String[] dept = {"Dept1","Dept2","Dept3","Dept4","Dept5","Dept6",
                        "Dept7","Dept8","Dept9","Dept10","Dept11","Dept12"};
        JComboBox<String> deptOpt = new JComboBox<>(dept);
        deptOpt.setBounds(150, 140, 100, 30);
        
        JLabel gender = new JLabel ("Gender: ");
        gender.setBounds(50, 170, 100, 30);
        JRadioButton male = new JRadioButton("Male");
        male.setBounds(150, 170, 100, 30);
        JRadioButton female = new JRadioButton("Female");
        female.setBounds(250, 170, 100, 30);
        JRadioButton other = new JRadioButton("Other");
        other.setBounds(350, 170, 100, 30);
        
        JLabel hobbies = new JLabel ("Hobbies: ");
        hobbies.setBounds(50, 200, 100, 30);
        JCheckBox music = new JCheckBox("Music");
        music.setBounds(150, 200, 100, 30);
        JCheckBox sports = new JCheckBox("Sports");
        sports.setBounds(250, 200, 100, 30);
        
        add(panel);
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(ageLabel);
        panel.add(ageField);
        panel.add(phoneLabel);
        panel.add(phoneField);
        panel.add(nameLabel);
        panel.add(deptLabel);
        panel.add(deptOpt);
        panel.add(gender);
        panel.add(male);
        panel.add(female);
        panel.add(other);
        panel.add(hobbies);
        panel.add(music);
        panel.add(sports);
        panel.setLayout(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public static void main(String[] args){
        Question1 q1 = new Question1();
        q1.setVisible(true);
    }
}