import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class UserManagementPanel extends JPanel {

    JTable table;
    DefaultTableModel model;
    JTextField searchField;

    public UserManagementPanel() {

        setLayout(new BorderLayout());

        // Top panel
        JPanel top = new JPanel();

        searchField = new JTextField(15);
        JButton blockBtn = new JButton("Block");
        JButton unblockBtn = new JButton("Unblock");
        JButton deleteBtn = new JButton("Delete");

        top.add(new JLabel("Search User:"));
        top.add(searchField);
        top.add(blockBtn);
        top.add(unblockBtn);
        top.add(deleteBtn);

        add(top, BorderLayout.NORTH);

        // Table setup
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"S.N", "ID", "Name", "Email", "Status"});

        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        add(scroll, BorderLayout.CENTER);

        // Load users
        loadUsers();

        // Live search
        searchField.getDocument().addDocumentListener(new DocumentListener(){

            public void insertUpdate(DocumentEvent e){
                searchUsers();
            }

            public void removeUpdate(DocumentEvent e){
                searchUsers();
            }

            public void changedUpdate(DocumentEvent e){
                searchUsers();
            }
        });

        // Block user
        blockBtn.addActionListener(e -> updateStatus("Blocked"));

        // Unblock user
        unblockBtn.addActionListener(e -> updateStatus("Active"));

        // Delete user
        deleteBtn.addActionListener(e -> deleteUser());
    }

    // Load users from file
    void loadUsers(){

        model.setRowCount(0);
        int sn = 1;

        try(BufferedReader br = new BufferedReader(new FileReader("users.txt"))){

            String line;

            while((line = br.readLine()) != null){

                String[] data = line.split(",");

                model.addRow(new Object[]{
                        sn,
                        data[0],
                        data[1],
                        data[2],
                        data[3]
                });

                sn++;
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // Live search
    void searchUsers(){

        model.setRowCount(0);
        int sn = 1;

        String keyword = searchField.getText().toLowerCase();

        try(BufferedReader br = new BufferedReader(new FileReader("users.txt"))){

            String line;

            while((line = br.readLine()) != null){

                if(line.toLowerCase().contains(keyword)){

                    String[] data = line.split(",");

                    model.addRow(new Object[]{
                            sn,
                            data[0],
                            data[1],
                            data[2],
                            data[3]
                    });

                    sn++;
                }
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // Block / Unblock user
    void updateStatus(String status){

        int row = table.getSelectedRow();

        if(row == -1){
            JOptionPane.showMessageDialog(this,"Select a user first");
            return;
        }

        String id = model.getValueAt(row,1).toString();

        ArrayList<String> list = new ArrayList<>();

        try(BufferedReader br = new BufferedReader(new FileReader("users.txt"))){

            String line;

            while((line = br.readLine()) != null){

                String[] data = line.split(",");

                if(data[0].equals(id)){
                    data[3] = status;
                    line = String.join(",", data);
                }

                list.add(line);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        try(PrintWriter pw = new PrintWriter(new FileWriter("users.txt"))){

            for(String s : list){
                pw.println(s);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        loadUsers();
    }

    // Delete user with confirmation
    void deleteUser(){

        int row = table.getSelectedRow();

        if(row == -1){
            JOptionPane.showMessageDialog(this,"Select a user first");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this user?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if(confirm != JOptionPane.YES_OPTION){
            return;
        }

        String id = model.getValueAt(row,1).toString();

        ArrayList<String> list = new ArrayList<>();

        try(BufferedReader br = new BufferedReader(new FileReader("users.txt"))){

            String line;

            while((line = br.readLine()) != null){

                if(!line.startsWith(id + ",")){
                    list.add(line);
                }
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        try(PrintWriter pw = new PrintWriter(new FileWriter("users.txt"))){

            for(String s : list){
                pw.println(s);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        loadUsers();
    }
}