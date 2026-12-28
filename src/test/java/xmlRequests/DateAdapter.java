package xmlRequests;

import java.text.SimpleDateFormat;
import java.util.Date;

import javax.xml.bind.annotation.adapters.XmlAdapter;

public class DateAdapter extends XmlAdapter<String, Date>{
	

	private static final ThreadLocal<SimpleDateFormat> dateFormat = ThreadLocal.withInitial(() -> new SimpleDateFormat("yyyy-MM-dd"));
	
	@Override
	
	public Date unmarshal(String v) throws Exception
	
	{
		
		return dateFormat.get().parse(v);
		
	}
	
	
public String marshal(Date v) throws Exception
	
	{
		
	return dateFormat.get().format(v);
	
	}
	

}
