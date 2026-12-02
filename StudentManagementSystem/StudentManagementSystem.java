package StudentManagementSystem;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;

public class StudentManagementSystem extends JFrame implements ActionListener {

    JTextField id, first, last, phone, search;
    JTextArea address;
    JRadioButton male, female;
    JButton add, edit, remove;
    JTable table;
    DefaultTableModel model;
    TableRowSorter<DefaultTableModel> sorter;

    StudentManagementSystem() {
        setTitle("STUDENT MANAGEMENT SYSTEM");
        setSize(1120, 700);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setBackground(new Color(215,220,232));

        JLabel title = new JLabel("STUDENT MANAGEMENT SYSTEM");
        title.setFont(new Font("Arial",Font.BOLD,30));
        title.setBounds(270,20,650,55);
        add(title);

        String[] labels = {"Id:","First Name:","Last Name:","Sex:","Phone:","Address:"};
        int[] y = {140,200,260,300,360,440};

        for(int i=0; i<labels.length; i++) {
            JLabel l = new JLabel(labels[i]);
            l.setBounds(30,y[i],130,30);
            l.setFont(new Font("Arial",Font.BOLD,15));
            add(l);
        }
   
        id = new JTextField();
        first = new JTextField();
        last = new JTextField();
        phone = new JTextField();
        address = new JTextArea();

        JTextField[] fields = {id,first,last,phone};
        int[] pos = {140,200,260,360};

        for(int i=0; i<fields.length; i++) {
            fields[i].setBounds(170,pos[i],330,30);
            add(fields[i]);
        }

        address.setBounds(170,440,330,100);
        add(address);

        male = new JRadioButton("Male");
        female = new JRadioButton("Female");

        male.setBounds(170,300,80,30);
        female.setBounds(260,300,100,30);
        male.setOpaque(false);
        female.setOpaque(false);

        ButtonGroup group = new ButtonGroup();
        group.add(male);
        group.add(female);
        add(male);
        add(female);

        JLabel sl = new JLabel("Enter Value To Search");
        sl.setBounds(550,115,180,30);
        add(sl);

        search = new JTextField();
        search.setBounds(730,115,340,30);
        add(search);

        model = new DefaultTableModel(
            new String[]{"Id","First Name","Last Name","Sex","Phone","Address"},0);

        table = new JTable(model);
        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(550,165,520,400);
        add(sp);

        String[][] data = {
            {"2K26/IT/23","FIZA","KHOKHAR","Female","03356578","PAKISTAN"},
            {"N.JH","BJHY","NHJ","Female","8KMKJK","BHGT"},
            {"T54.JI5Y","YHYYH4T","HYHYHH","Male","MGREI9J","TKREIT3I"},
            {"NR43JT","RTH23","N4JJ","Male","3R4NJH","RN4JHR"},
            {"4NJH534N","R3NT","4NT2","Male","4JI3","4RNJ34"},
            {"TNU3RT","N34UH43","4H34U","Male","344JRHIU34","34B5"}
        };

        for(String[] row : data)
            model.addRow(row);

        add = new JButton("Add");
        edit = new JButton("Edit");
        remove = new JButton("Remove");

        remove.setBounds(55,590,140,40);
        edit.setBounds(210,590,140,40);
        add.setBounds(365,590,140,40);

        remove.setForeground(Color.RED);
        edit.setForeground(new Color(0,130,100));
        add.setForeground(new Color(0,150,50));

        add(add);
        add(edit);
        add(remove);

        add.addActionListener(this);
        edit.addActionListener(this);
        remove.addActionListener(this);

        search.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                sorter.setRowFilter(search.getText().isEmpty() ? null :
                    RowFilter.regexFilter("(?i)" +
                    java.util.regex.Pattern.quote(search.getText())));
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String sex = male.isSelected() ? "Male" : "Female";

        Object[] row = {
            id.getText(), first.getText(), last.getText(),
            sex, phone.getText(), address.getText()
        };

        if(e.getSource()==add) {
            model.addRow(row);
        }
        else if(e.getSource()==edit && table.getSelectedRow()!=-1) {
            int r = table.convertRowIndexToModel(table.getSelectedRow());
            for(int i=0; i<row.length; i++)
                model.setValueAt(row[i],r,i);
        }
        else if(e.getSource()==remove && table.getSelectedRow()!=-1) {
            model.removeRow(table.convertRowIndexToModel(table.getSelectedRow()));
        }
    }

    public static void main(String[] args) {
        new StudentManagementSystem();
    }
}
