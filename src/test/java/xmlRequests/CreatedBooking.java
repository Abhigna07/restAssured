package xmlRequests;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlRootElement(name = "created-booking")
@XmlType(propOrder = { "bookingid", "booking" })
public class CreatedBooking {
	
	 private int bookingid;
	    private Booking booking;
	
	@XmlElement
    public int getBookingid() {
        return bookingid;
    }

   public void setBookingid(int bookingid) {
        this.bookingid = bookingid;
    }

    @XmlElement
    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

}
