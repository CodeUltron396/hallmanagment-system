import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class DashboardStatsPanel extends JPanel {

    int staffCount = 0;
    int userCount = 0;
    int bookingCount = 0;
    int revenue = 0;

    CardLayout cardLayout;
    JPanel mainPanel;

    public DashboardStatsPanel(CardLayout cardLayout, JPanel mainPanel){

        this.cardLayout = cardLayout;
        this.mainPanel = mainPanel;

        setLayout(new GridLayout(2,2,25,25));
        setBorder(BorderFactory.createEmptyBorder(40,40,40,40));
        setBackground(new Color(230,230,230));

        loadStats();

        add(createCard("Total Staff",staffCount,new Color(70,130,180),"staff"));
        add(createCard("Total Users",userCount,new Color(60,179,113),"users"));
        add(createCard("Total Bookings",bookingCount,new Color(255,165,0),"bookings"));
        add(createCard("Total Revenue",revenue,new Color(220,20,60),"analytics"));
    }

    JPanel createCard(String title,int value,Color color,String page){

        JPanel card = new JPanel(new BorderLayout());

        card.setBackground(color);
        card.setBorder(BorderFactory.createEmptyBorder(25,25,25,25));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial",Font.BOLD,18));

        JLabel valueLabel = new JLabel(String.valueOf(value));
        valueLabel.setForeground(Color.WHITE);
        valueLabel.setFont(new Font("Arial",Font.BOLD,40));
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);

        card.add(titleLabel,BorderLayout.NORTH);
        card.add(valueLabel,BorderLayout.CENTER);

        /* Hover + Click Events */

        card.addMouseListener(new MouseAdapter(){

            public void mouseEntered(MouseEvent e){

                card.setBackground(color.brighter());
                card.setBorder(BorderFactory.createLineBorder(Color.WHITE,3));
            }

            public void mouseExited(MouseEvent e){

                card.setBackground(color);
                card.setBorder(BorderFactory.createEmptyBorder(25,25,25,25));
            }

            public void mouseClicked(MouseEvent e){

                cardLayout.show(mainPanel,page);
            }
        });

        return card;
    }

    void loadStats(){

        /* STAFF COUNT */

        try(BufferedReader br = new BufferedReader(new FileReader("staff.txt"))){

            while(br.readLine()!=null){
                staffCount++;
            }

        }catch(Exception e){}

        /* USER COUNT */

        try(BufferedReader br = new BufferedReader(new FileReader("users.txt"))){

            while(br.readLine()!=null){
                userCount++;
            }

        }catch(Exception e){}

        /* BOOKING + REVENUE */

        try(BufferedReader br = new BufferedReader(new FileReader("bookings.txt"))){

            String line;

            while((line = br.readLine()) != null){

                bookingCount++;

                String[] data = line.split(",");

                if(data.length >= 8){

                    revenue += Integer.parseInt(data[7]);
                }
            }

        }catch(Exception e){}
    }
}