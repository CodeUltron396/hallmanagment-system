import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class StaffManagementPanel extends JPanel {

    JTable table;
    DefaultTableModel model;
    JTextField searchField;

    public StaffManagementPanel(){

        setLayout(new BorderLayout());

        JPanel top = new JPanel();

        searchField = new JTextField(15);

        JButton addBtn = new JButton("Add Staff");
        JButton editBtn = new JButton("Edit");
        JButton deleteBtn = new JButton("Delete");

        top.add(new JLabel("Search Staff:"));
        top.add(searchField);
        top.add(addBtn);
        top.add(editBtn);
        top.add(deleteBtn);

        add(top, BorderLayout.NORTH);

        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"S.N","ID","Name","Email"});

        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        add(scroll, BorderLayout.CENTER);

        loadStaff();

        // Live search
        searchField.getDocument().addDocumentListener(new DocumentListener(){

            public void insertUpdate(DocumentEvent e){
                searchStaff();
            }

            public void removeUpdate(DocumentEvent e){
                searchStaff();
            }

            public void changedUpdate(DocumentEvent e){
                searchStaff();
            }
        });

        addBtn.addActionListener(e -> addStaff());
        editBtn.addActionListener(e -> editStaff());
        deleteBtn.addActionListener(e -> deleteStaff());
    }

    // Load staff
    void loadStaff(){

        model.setRowCount(0);

        int sn = 1;

        try(BufferedReader br = new BufferedReader(new FileReader("staff.txt"))){

            String line;

            while((line = br.readLine()) != null){

                String[] data = line.split(",");

                model.addRow(new Object[]{
                        sn,
                        data[0],
                        data[1],
                        data[2]
                });

                sn++;
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // Search staff
    void searchStaff(){

        model.setRowCount(0);

        int sn = 1;

        String keyword = searchField.getText().toLowerCase();

        try(BufferedReader br = new BufferedReader(new FileReader("staff.txt"))){

            String line;

            while((line = br.readLine()) != null){

                if(line.toLowerCase().contains(keyword)){

                    String[] data = line.split(",");

                    model.addRow(new Object[]{
                            sn,
                            data[0],
                            data[1],
                            data[2]
                    });

                    sn++;
                }
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // Generate next ID
    String generateID(){

        int max = 0;

        try(BufferedReader br = new BufferedReader(new FileReader("staff.txt"))){

            String line;

            while((line = br.readLine()) != null){

                String[] data = line.split(",");

                int num = Integer.parseInt(data[0].substring(1));

                if(num > max){
                    max = num;
                }
            }

        }catch(Exception e){}

        return "S" + String.format("%02d", max + 1);
    }

    // Add staff
    void addStaff(){

        JTextField name = new JTextField();
        JTextField email = new JTextField();

        Object[] fields = {
                "Name:", name,
                "Email:", email
        };

        int option = JOptionPane.showConfirmDialog(
                this,
                fields,
                "Add Staff",
                JOptionPane.OK_CANCEL_OPTION
        );

        if(option == JOptionPane.OK_OPTION){

            String id = generateID();

            try(PrintWriter pw = new PrintWriter(new FileWriter("staff.txt",true))){

                pw.println(id + "," + name.getText() + "," + email.getText());

            }catch(Exception e){
                e.printStackTrace();
            }

            loadStaff();
        }
    }

    // Edit staff
    void editStaff(){

        int row = table.getSelectedRow();

        if(row == -1){
            JOptionPane.showMessageDialog(this,"Select staff first");
            return;
        }

        String id = model.getValueAt(row,1).toString();
        String name = model.getValueAt(row,2).toString();
        String email = model.getValueAt(row,3).toString();

        JTextField nameField = new JTextField(name);
        JTextField emailField = new JTextField(email);

        Object[] fields = {
                "Name:", nameField,
                "Email:", emailField
        };

        int option = JOptionPane.showConfirmDialog(
                this,
                fields,
                "Edit Staff",
                JOptionPane.OK_CANCEL_OPTION
        );

        if(option != JOptionPane.OK_OPTION){
            return;
        }

        ArrayList<String> list = new ArrayList<>();

        try(BufferedReader br = new BufferedReader(new FileReader("staff.txt"))){

            String line;

            while((line = br.readLine()) != null){

                String[] data = line.split(",");

                if(data[0].equals(id)){
                    line = id + "," + nameField.getText() + "," + emailField.getText();
                }

                list.add(line);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        try(PrintWriter pw = new PrintWriter(new FileWriter("staff.txt"))){

            for(String s : list){
                pw.println(s);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        loadStaff();
    }

    // Delete staff
    void deleteStaff(){

        int row = table.getSelectedRow();

        if(row == -1){
            JOptionPane.showMessageDialog(this,"Select staff first");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this staff?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if(confirm != JOptionPane.YES_OPTION){
            return;
        }

        String id = model.getValueAt(row,1).toString();

        ArrayList<String> list = new ArrayList<>();

        try(BufferedReader br = new BufferedReader(new FileReader("staff.txt"))){

            String line;

            while((line = br.readLine()) != null){

                if(!line.startsWith(id + ",")){
                    list.add(line);
                }
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        try(PrintWriter pw = new PrintWriter(new FileWriter("staff.txt"))){

            for(String s : list){
                pw.println(s);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        loadStaff();
    }
}