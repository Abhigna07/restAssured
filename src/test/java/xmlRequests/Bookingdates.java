package xmlRequests;





import java.util.Date;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;


@XmlAccessorType(XmlAccessType.PROPERTY)
@XmlType(propOrder = { "checkin","checkout" })
public class Bookingdates {
	

    
    
	
	private Date checkin;
	private Date checkout;
	

	
	
	@XmlElement
//@XmlSchemaType(name = "DateAdapter")
  @XmlJavaTypeAdapter(DateAdapter.class)
	public Date getCheckin() {
		return checkin;
	}
	public void setCheckin(Date checkin) {
		this.checkin = checkin;
	}
	
	@XmlElement
	//@XmlSchemaType(name = "DateAdapter")
	@XmlJavaTypeAdapter(DateAdapter.class)
	public Date getCheckout() {
		return checkout;
	}
	public void setCheckout(Date checkout) {
		this.checkout = checkout;
	}
	
	
	/*@Override
	
	public String toString()
	
	{
		 return "[checkin: " + checkin.toString() + "; checkout: " + checkout.toString() + "]";
		
	}*/

}
