import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Question6 extends JFrame {
    private void checkFields(JTextField nameField, JTextField ageField, JTextField phoneField,
                             JRadioButton male, JRadioButton female, JRadioButton other,
                             JButton submitBtn) {

        if(!nameField.getText().isEmpty()
           && !ageField.getText().isEmpty()
           && !phoneField.getText().isEmpty()
           && (male.isSelected() || female.isSelected() || other.isSelected())) {
            submitBtn.setEnabled(true);
        } else {
            submitBtn.setEnabled(false);
        }
    }

    public Question6() {
        setTitle("Component Selection - Question 6");
        setSize(700, 700);
        setLayout(null);

        JPanel panel = new JPanel();
        panel.setBounds(20, 30, 650, 600);
        panel.setBorder(BorderFactory.createLineBorder(Color.BLUE));
        panel.setLayout(null);
        add(panel);

        JLabel nameLabel = new JLabel("Student Name: ");
        nameLabel.setBounds(50, 50, 100, 30);
        JTextField nameField = new JTextField();
        nameField.setBounds(150, 50, 100, 30);

        JLabel ageLabel = new JLabel("Age: ");
        ageLabel.setBounds(50, 90, 100, 30);
        JTextField ageField = new JTextField();
        ageField.setBounds(150, 90, 100, 30);

        JLabel phoneLabel = new JLabel("Phone: ");
        phoneLabel.setBounds(50, 130, 100, 30);
        JTextField phoneField = new JTextField();
        phoneField.setBounds(150, 130, 100, 30);

        JLabel deptLabel = new JLabel("Department: ");
        deptLabel.setBounds(50, 170, 100, 30);
        String[] dept = {"Dept1","Dept2","Dept3","Dept4","Dept5","Dept6",
                         "Dept7","Dept8","Dept9","Dept10","Dept11","Dept12"};
        JComboBox<String> deptOpt = new JComboBox<>(dept);
        deptOpt.setBounds(150, 170, 100, 30);

        JLabel genderLabel = new JLabel("Gender: ");
        genderLabel.setBounds(50, 210, 100, 30);
        JRadioButton male = new JRadioButton("Male");
        male.setBounds(150, 210, 100, 30);
        JRadioButton female = new JRadioButton("Female");
        female.setBounds(250, 210, 100, 30);
        JRadioButton other = new JRadioButton("Other");
        other.setBounds(350, 210, 100, 30);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);
        genderGroup.add(other);

        JLabel hobbiesLabel = new JLabel("Hobbies: ");
        hobbiesLabel.setBounds(50, 250, 100, 30);
        JCheckBox music = new JCheckBox("Music");
        music.setBounds(150, 250, 100, 30);
        JCheckBox sports = new JCheckBox("Sports");
        sports.setBounds(250, 250, 100, 30);

        JButton submitBtn = new JButton("Submit");
        submitBtn.setBounds(50, 290, 120, 30);
        submitBtn.setEnabled(false); 
        submitBtn.setMnemonic('S'); 
        submitBtn.setToolTipText("Click or press Alt+S to submit the form");

        male.addActionListener(e -> checkFields(nameField, ageField, phoneField, male, female, other, submitBtn));
        female.addActionListener(e -> checkFields(nameField, ageField, phoneField, male, female, other, submitBtn));
        other.addActionListener(e -> checkFields(nameField, ageField, phoneField, male, female, other, submitBtn));

        nameField.setNextFocusableComponent(ageField);
        ageField.setNextFocusableComponent(phoneField);
        phoneField.setNextFocusableComponent(deptOpt);
        deptOpt.setNextFocusableComponent(male);
        male.setNextFocusableComponent(female);
        female.setNextFocusableComponent(other);
        other.setNextFocusableComponent(submitBtn);

        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(ageLabel);
        panel.add(ageField);
        panel.add(phoneLabel);
        panel.add(phoneField);
        panel.add(deptLabel);
        panel.add(deptOpt);
        panel.add(genderLabel);
        panel.add(male);
        panel.add(female);
        panel.add(other);
        panel.add(hobbiesLabel);
        panel.add(music);
        panel.add(sports);
        panel.add(submitBtn);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new Question6().setVisible(true);
    }
}