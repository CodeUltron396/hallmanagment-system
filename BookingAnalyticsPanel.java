import javax.swing.*;
import java.awt.*;
import java.io.*;

public class BookingAnalyticsPanel extends JPanel {

    int mainHall = 0;
    int conferenceHall = 0;
    int banquetHall = 0;

    public BookingAnalyticsPanel(){

        setBackground(Color.WHITE);

        loadData();
    }

    void loadData(){

        try{

            BufferedReader br = new BufferedReader(new FileReader("bookings.txt"));

            String line;

            while((line = br.readLine()) != null){

                String[] data = line.split(",");

                String hall = data[2];

                if(hall.equals("MainHall")) mainHall++;
                if(hall.equals("ConferenceHall")) conferenceHall++;
                if(hall.equals("BanquetHall")) banquetHall++;

            }

            br.close();

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    protected void paintComponent(Graphics g){

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        int width = getWidth();
        int height = getHeight();

        int barWidth = 100;

        int max = Math.max(mainHall, Math.max(conferenceHall, banquetHall));

        if(max == 0) max = 1;

        int scale = 200 / max;

        int mainHeight = mainHall * scale;
        int confHeight = conferenceHall * scale;
        int banHeight = banquetHall * scale;

        int x1 = width/4 - barWidth/2;
        int x2 = width/2 - barWidth/2;
        int x3 = width*3/4 - barWidth/2;

        int base = height - 80;

        g2.setColor(new Color(70,130,180));
        g2.fillRect(x1, base-mainHeight, barWidth, mainHeight);

        g2.setColor(new Color(60,179,113));
        g2.fillRect(x2, base-confHeight, barWidth, confHeight);

        g2.setColor(new Color(255,165,0));
        g2.fillRect(x3, base-banHeight, barWidth, banHeight);

        g2.setColor(Color.BLACK);

        g2.drawString("MainHall", x1+15, base+20);
        g2.drawString("Conference", x2+10, base+20);
        g2.drawString("Banquet", x3+20, base+20);

        g2.drawString(String.valueOf(mainHall), x1+40, base-mainHeight-10);
        g2.drawString(String.valueOf(conferenceHall), x2+40, base-confHeight-10);
        g2.drawString(String.valueOf(banquetHall), x3+40, base-banHeight-10);

        g2.setFont(new Font("Arial",Font.BOLD,18));
        g2.drawString("Hall Booking Analytics", width/2-110, 40);
    }
}

