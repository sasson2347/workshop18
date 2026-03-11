import javax.swing.*;
import java.awt.*;

public class Question4and5 extends JFrame
{
    public Question4and5(){

        setTitle("JTable");
        setSize(700,700);

        JPanel panel = new JPanel();
        panel.setBounds(20,30,650,600);
        panel.setBorder(BorderFactory.createLineBorder(Color.BLUE));
        panel.setLayout(null);
        
        String[] columns = {"ID","Name","Age","Department"};
        Object[][] values = {
            {101,"John",18,"Dept1"},
            {102,"Jack",17,"Dept2"},
            {103,"Joseph",21,"Dept3"},
            {104,"Joe",20,"Dept4"},
            {105,"Jane",19,"Dept5"}
        };
        
        JTable table = new JTable(values,columns){
            public boolean isCellEditable(int row,int column){
                return false;
            }
        };

        table.setRowHeight(30);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20,20,600,300);

        JButton btn = new JButton("Show Selected Row");
        btn.setBounds(20,350,200,30);

        btn.addActionListener(e -> {

            int selectedRow = table.getSelectedRow();

            if(selectedRow != -1){

                Object id = table.getValueAt(selectedRow,0);
                Object name = table.getValueAt(selectedRow,1);
                Object age = table.getValueAt(selectedRow,2);
                Object dept = table.getValueAt(selectedRow,3);

                JOptionPane.showMessageDialog(null,
                        "ID: "+id+
                        "\nName: "+name+
                        "\nAge: "+age+
                        "\nDepartment: "+dept);
            }
            else{
                JOptionPane.showMessageDialog(null,"Select a row");
            }
        });

        panel.add(scrollPane);
        panel.add(btn);

        add(panel);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args){
        Question4and5 q4 = new Question4and5();
        q4.setVisible(true);
    }
}