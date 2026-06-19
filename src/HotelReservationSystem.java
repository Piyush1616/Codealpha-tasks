import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
public class HotelReservationSystem extends JFrame {

    ArrayList<Room> rooms = new ArrayList<>();

    JButton searchButton, bookButton, cancelButton, viewButton, exitButton;

    public HotelReservationSystem() {

        rooms.add(new Room(101, "Standard", 1500, true));
        rooms.add(new Room(102, "Standard", 1500, true));
        rooms.add(new Room(201, "Deluxe", 2500, true));
        rooms.add(new Room(202, "Deluxe", 2500, true));
        rooms.add(new Room(301, "Suite", 4000, true));

        setTitle("Hotel Reservation System");
        setSize(400,400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("HOTEL RESERVATION SYSTEM");
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setFont(new Font("Arial",Font.BOLD,18));

        searchButton = new JButton("Search Rooms");
        bookButton = new JButton("Book Room");
        cancelButton = new JButton("Cancel Reservation");
        viewButton = new JButton("View Booking Details");
        exitButton = new JButton("Exit");

        setLayout(new GridLayout(6,1,10,10));

        add(title);
        add(searchButton);
        add(bookButton);
        add(cancelButton);
        add(viewButton);
        add(exitButton);

        exitButton.addActionListener(e -> System.exit(0));

        searchButton.addActionListener(e -> searchRooms());
        bookButton.addActionListener(e -> bookRoom());
        cancelButton.addActionListener(e -> cancelReservation());
        viewButton.addActionListener(e -> viewBookings());
        exitButton.addActionListener(e -> System.exit(0));
        setVisible(true);
    }

    public void searchRooms() {

        JFrame frame = new JFrame("Rooms");

        String columns[] = {"Room No","Category","Price","Status"};

        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(columns);

        JTable table = new JTable(model);

        for(Room r : rooms){

            model.addRow(new Object[]{
                    r.roomNo,
                    r.category,
                    r.price,
                    r.available ? "Available" : "Booked"
            });

        }

        JScrollPane pane = new JScrollPane(table);

        frame.add(pane);

        frame.setSize(500,300);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void bookRoom() {

        try {

            String name =
                    JOptionPane.showInputDialog("Enter Customer Name");

            String phone =
                    JOptionPane.showInputDialog("Enter Phone Number");

            int roomNo =
                    Integer.parseInt(
                            JOptionPane.showInputDialog(
                                    "Enter Room Number"));

            for (Room r : rooms) {

                if (r.roomNo == roomNo && r.available) {

                    int choice =
                            JOptionPane.showConfirmDialog(
                                    null,
                                    "Amount = ₹" + r.price +
                                            "\n\nPayment Successful!\nProceed Booking?",
                                    "Payment",
                                    JOptionPane.YES_NO_OPTION);

                    if (choice == 0) {

                        r.available = false;

                        BufferedWriter bw =
                                new BufferedWriter(
                                        new FileWriter(
                                                "bookings.txt", true));

                        bw.write(name + "," +
                                phone + "," +
                                roomNo + "," +
                                r.category + "," +
                                r.price);

                        bw.newLine();

                        bw.close();

                        JOptionPane.showMessageDialog(
                                null,
                                "Payment Successful!\nBooking Successful");

                        return;
                    }
                }
            }

            JOptionPane.showMessageDialog(
                    null,
                    "Room Not Available");

        }

        catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void cancelReservation() {

        try {

            int roomNo =
                    Integer.parseInt(
                            JOptionPane.showInputDialog(
                                    "Enter Room Number"));

            for (Room r : rooms) {

                if (r.roomNo == roomNo) {

                    r.available = true;

                    JOptionPane.showMessageDialog(
                            null,
                            "Reservation Cancelled");

                    return;
                }
            }

        }

        catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void viewBookings() {

        JFrame frame = new JFrame("Booking Details");

        String columns[] = {
                "Name",
                "Phone",
                "Room No",
                "Category",
                "Amount"
        };

        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(columns);

        JTable table = new JTable(model);

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader("bookings.txt"));

            String line;

            while ((line = br.readLine()) != null) {

                String data[] = line.split(",");

                model.addRow(new Object[]{
                        data[0],
                        data[1],
                        data[2],
                        data[3],
                        data[4]
                });
            }

            br.close();

        }

        catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    "No Bookings Found");

        }

        JScrollPane pane = new JScrollPane(table);

        frame.add(pane);

        frame.setSize(700,300);

        frame.setLocationRelativeTo(null);

        frame.setVisible(true);

    }

    public static void main(String[] args) {

        new HotelReservationSystem();
    }
}