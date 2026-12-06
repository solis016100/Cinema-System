/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finallll;

/**
 *
 * @author Uanse
 */
public class BookingManager implements CsvFormatable{

    private String bookingID;
    private String movieTitle;
    private String seat;
    private String hallNo;
    private String time;
    private String date;
    private String ticketType;
    private String payment;
    private String amount;

    public BookingManager(String bookingID, String movieTitle, String seat,
                   String hallNo, String time, String date,
                   String ticketType, String payment, String amount) {

        this.bookingID = bookingID;
        this.movieTitle = movieTitle;
        this.seat = seat;
        this.hallNo = hallNo;
        this.time = time;
        this.date = date;
        this.ticketType = ticketType;
        this.payment = payment;
        this.amount = amount;
    }

    // getters
    public String getBookingID() { 
        return bookingID; }
    
    public String getSeat() { 
        return seat; }
    
    public String getMovieTitle() { 
        return movieTitle; }
    
    public String getHallNo() { 
        return hallNo; }
    
    public String getTime() { 
        return time; }
    
    public String getDate() { 
        return date; }
    
    public String getTicketType() { 
        return ticketType; }
    
    public String getPayment() { 
        return payment; }
    
    public String getAmount() { 
        return amount; }

    @Override
    public String toCSV() {
        return bookingID + "|" + movieTitle + "|" + seat + "|" + hallNo + "|" + time + "|" + date + "|" + ticketType + "|" + payment;
    }



}
