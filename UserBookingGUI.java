import javax.swing.*;
import java.awt.*;
import java.io.*;

public class UserBookingGUI extends JFrame {

    JComboBox<String> hallCombo;
    JTextField dateField;
    JTextField startField;
    JTextField endField;

    JButton priceBtn;
    JButton bookBtn;

    JLabel priceLabel;

    public UserBookingGUI(){

        setTitle("Hall Booking");
        setSize(400,350);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(7,2,10,10));

        add(new JLabel("Select Hall"));
        hallCombo = new JComboBox<>(new String[]{
                "MainHall",
                "ConferenceHall",
                "BanquetHall"
        });
        add(hallCombo);

        add(new JLabel("Date (YYYY-MM-DD)"));
        dateField = new JTextField();
        add(dateField);

        add(new JLabel("Start Hour (0-23)"));
        startField = new JTextField();
        add(startField);

        add(new JLabel("End Hour (0-23)"));
        endField = new JTextField();
        add(endField);

        priceBtn = new JButton("Calculate Price");
        bookBtn = new JButton("Book Hall");

        add(priceBtn);
        add(bookBtn);

        priceLabel = new JLabel("Total Price: ");
        add(priceLabel);

        setVisible(true);

        /* Calculate price button */

        priceBtn.addActionListener(e -> calculatePrice());

        /* Booking button */

        bookBtn.addActionListener(e -> bookHall());

    }

    void calculatePrice(){

        try{

            String hall = hallCombo.getSelectedItem().toString();
            int start = Integer.parseInt(startField.getText());
            int end = Integer.parseInt(endField.getText());

            int hours = end - start;

            int pricePerHour = getHallPrice(hall);

            int totalPrice = hours * pricePerHour;

            priceLabel.setText("Total Price: ¥ " + totalPrice);

        }catch(Exception ex){
            JOptionPane.showMessageDialog(this,"Invalid input");
        }

    }

    void bookHall(){

        try{

            String hall = hallCombo.getSelectedItem().toString();
            String date = dateField.getText();

            int start = Integer.parseInt(startField.getText());
            int end = Integer.parseInt(endField.getText());

            if(isHallAlreadyBooked(hall,date,start,end)){
                JOptionPane.showMessageDialog(this,
                        "Hall already booked for this time!");
                return;
            }

            int hours = end - start;
            int pricePerHour = getHallPrice(hall);
            int totalPrice = hours * pricePerHour;

            String bookingID = "B" + System.currentTimeMillis();

            FileWriter fw = new FileWriter("bookings.txt",true);

            fw.write(
                    bookingID + "," +
                    "User" + "," +
                    hall + "," +
                    date + "," +
                    start + "," +
                    end + "," +
                    hours + "," +
                    totalPrice + "\n"
            );

            fw.close();

            JOptionPane.showMessageDialog(this,"Booking Successful!");

        }catch(Exception e){
            e.printStackTrace();
        }

    }

    boolean isHallAlreadyBooked(String hall,String date,int startHour,int endHour){

        try{

            BufferedReader br = new BufferedReader(new FileReader("bookings.txt"));

            String line;

            while((line = br.readLine()) != null){

                String[] data = line.split(",");

                String bookedHall = data[2];
                String bookedDate = data[3];

                int bookedStart = Integer.parseInt(data[4]);
                int bookedEnd = Integer.parseInt(data[5]);

                if(bookedHall.equals(hall) && bookedDate.equals(date)){

                    if(startHour < bookedEnd && endHour > bookedStart){

                        br.close();
                        return true;

                    }

                }

            }

            br.close();

        }catch(Exception e){
            e.printStackTrace();
        }

        return false;

    }

    int getHallPrice(String hall){

        if(hall.equals("MainHall")) return 200;
        if(hall.equals("ConferenceHall")) return 150;
        if(hall.equals("BanquetHall")) return 300;

        return 0;

    }

}