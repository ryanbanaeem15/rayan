import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class TravelBookingSystem extends  JFrame {
    private  ArrayList<Flight> flights=new ArrayList<>();
    private ArrayList<Booking> bookings=new ArrayList<>();
    private DefaultButtonModel flightTableModel, bookingTableModel;


    public TravelBookingSystem() {
    setTitle("Travel Booking System");
    setSize(800,500);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    setLayout(new BorderLayout());
    //initialize filghts
     initialize Flight();

     //Flight Table
        String[]flightColumns = {"Flight Number" ,"Origin","Destination","Departure","Arrival","price"};
        flightTableModel= new DefaultTableModel(flightColumns,0);
        JTable flightTable=new JTable(flightTableModel);
        refreshFlightTable();

        //booking Table
        String[] bookingColumns ={"Booking ID ", "Passenger name","Flight Number","Origin","Destination","price"};
        bookingTableModel =new DefaultTableModel(bookingColumns,0)
         JTable bookingTable =new JTable(bookingTableModel);
        //Buttons
        JPanel panelButtons=new JPanel();
        JButton btnSearch=new JButton("Search Flight");
        JButton btnBook=new JButton("Book Flight");
        JButton btnShowBookings=new JButton("view Bookings");
        panelButtons.add(btnSearch);
        panelButtons.add(btnBook);
        panelButtons.add(btnShowBookings);
        add(new JScrollPane(flightTable),BorderLayout.CENTER);
        add(panelButtons ,BorderLayout.SOUTH);

        //Button Actions
        btnSearch.addActionListener(e -> ){
            String city=JOptionPane.showInputDialog("Enter City:");
            flightTableModel.setRowCount(0);
            for (Flight f: flight);
            if (f.origin.equalsIqnoreCase(city) ||f.destination.equlsIqnoreCase(city)) {
              flightTableModel.addRow(new Object[]){f.flightNumber.f.origin,f.destination,f.departureTime,f.arrivalTime,f.price});

            btnBook.addActionListener(e -> {
                int SelectedRow=flightTable.getSelectedRow();
                if (selectedRow==-1) {
                    JOptionPane.showInputDialog(this,"please select a flight to book!");
                    return;
                    String passengerName=JOptionPane.showInputDialog("Enter passenger name:");
                    flight f =flights.get(selectedRow);
                    bookings.add(new Booking(UUID.randomUUID().toString(),passengerName,b.flight.flight Number,.flight.origin,b.flight.destination,b.flight.price});
                    JOptionPane.showMessageDialog(this,"Booking successful!");

                    btnShowBookings.addActionListener(e-> {
                        bookingTableModel.setRowCount(0);
                        for (Booking b:bookings) {
                            bookingTableModel.addRow(new obejact[]{b.bookingID,.passngerName,b,.flight,.b ,.flight ,.flightNumber,b,flight.destination,b.flight.price});
                            JOptionPane.showMessageDialog(this,new JScrollPane(bookingTable),"All Bookings",JOptionPane.INFORMATION_MESSAGE)

                                setVisible(true);

                            private void initialize Flight {
                             flights.add(new FLight("FL001","Riyadh","Jeddah","09:00","10:30",500));
                             flights.add(new FLight("FL002","Riyadh","Dammam","11:00","12:30,"400));
                             flights.add(new FLight)("FL003"),"Jeddah","Dammam","14:00","1530",450));
                            flights.add((new Flight("FL004"),"Dammam","Riyadh","16:00","17:30",400));
                            flights.add(new Flight)"FL005","Jeddah","Riyadh","18:00","19:30",500));

                              private void refreshFlightTable() {
                                  flightTableModel.setRowcount(0);
                                  for (Flight f:flights) {
                                      flightTableModel.addRow(new Object[](f.flightNumber,f.origin,f.destination,f.departureTime,f.arrivalTime,f.price})

                                  }public static  void main(String[] args) {
                                  swingUtilities.inovkeLater(TravelBookingSystem::new);
                                  class Flight {
                                   String flightnumber,origin,destination,departureTime,arrivalTime:
                                   double price;
                                   public Flight (String fn, String o,String d,String dep ,String arr,double p) {
                                       class Booking
                                       String bookingID, String passengerName;
                                       Flight flight;
                                       public Booking (String id ,String name,Flight f){
                                           bookingID=id;passengerName=name;flight=f;
                                       }
                                       )
                                   }
                                  }
                                }

                                }

                        }


                    )
                }
            });
            }














}



  }
}
