import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.time.LocalDate;

public class BookingManagementPanel extends JPanel {

    JTable table;
    DefaultTableModel model;

    JTextField searchField;
    JButton searchBtn;

    JButton allBtn;
    JButton upcomingBtn;
    JButton pastBtn;
    JButton cancelBtn;

    public BookingManagementPanel() {

        setLayout(new BorderLayout());

        /* -------- TOP PANEL -------- */

        JPanel topPanel = new JPanel();

        searchField = new JTextField(15);
        searchBtn = new JButton("Search");

        allBtn = new JButton("All");
        upcomingBtn = new JButton("Upcoming");
        pastBtn = new JButton("Past");

        topPanel.add(new JLabel("Search User/Hall:"));
        topPanel.add(searchField);
        topPanel.add(searchBtn);

        topPanel.add(allBtn);
        topPanel.add(upcomingBtn);
        topPanel.add(pastBtn);

        add(topPanel, BorderLayout.NORTH);

        /* -------- TABLE -------- */

        model = new DefaultTableModel();

        model.setColumnIdentifiers(new String[]{
                "S.N",
                "BookingID",
                "User",
                "Hall",
                "Date",
                "Start",
                "End",
                "Hours",
                "Price"
        });

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        /* -------- BOTTOM PANEL -------- */

        JPanel bottomPanel = new JPanel();

        cancelBtn = new JButton("Cancel Booking");

        bottomPanel.add(cancelBtn);

        add(bottomPanel, BorderLayout.SOUTH);

        /* -------- LOAD DATA -------- */

        loadBookings("all");

        /* -------- BUTTON EVENTS -------- */

        allBtn.addActionListener(e -> loadBookings("all"));

        upcomingBtn.addActionListener(e -> loadBookings("upcoming"));

        pastBtn.addActionListener(e -> loadBookings("past"));

        searchBtn.addActionListener(e -> searchBookings());

        cancelBtn.addActionListener(e -> cancelBooking());
    }

    /* -------- LOAD BOOKINGS -------- */

    void loadBookings(String type) {

        model.setRowCount(0);

        int sn = 1;

        LocalDate today = LocalDate.now();

        try (BufferedReader br = new BufferedReader(new FileReader("bookings.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                LocalDate bookingDate = LocalDate.parse(data[3]);

                boolean show = false;

                if (type.equals("all")) {
                    show = true;
                }

                else if (type.equals("upcoming") && bookingDate.isAfter(today)) {
                    show = true;
                }

                else if (type.equals("past") && bookingDate.isBefore(today)) {
                    show = true;
                }

                if (show) {

                    model.addRow(new Object[]{
                            sn,
                            data[0],
                            data[1],
                            data[2],
                            data[3],
                            data[4],
                            data[5],
                            data[6],
                            data[7]
                    });

                    sn++;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* -------- SEARCH BOOKINGS -------- */

    void searchBookings() {

        String keyword = searchField.getText().toLowerCase();

        model.setRowCount(0);

        int sn = 1;

        try (BufferedReader br = new BufferedReader(new FileReader("bookings.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                if (data[1].toLowerCase().contains(keyword)
                        || data[2].toLowerCase().contains(keyword)) {

                    model.addRow(new Object[]{
                            sn,
                            data[0],
                            data[1],
                            data[2],
                            data[3],
                            data[4],
                            data[5],
                            data[6],
                            data[7]
                    });

                    sn++;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* -------- CANCEL BOOKING -------- */

    void cancelBooking() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(this,
                    "Please select a booking to cancel");

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to cancel this booking?",
                "Confirm",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String bookingID = model.getValueAt(selectedRow, 1).toString();

        File inputFile = new File("bookings.txt");
        File tempFile = new File("temp.txt");

        try {

            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile));

            String line;

            while ((line = br.readLine()) != null) {

                if (!line.startsWith(bookingID + ",")) {

                    bw.write(line);
                    bw.newLine();
                }
            }

            br.close();
            bw.close();

            inputFile.delete();
            tempFile.renameTo(inputFile);

            JOptionPane.showMessageDialog(this,
                    "Booking cancelled successfully!");

            loadBookings("all");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
