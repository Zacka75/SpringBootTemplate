package my.maven.project.converter;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 12 Agosto 2022
 * @Updated 1 Settembre 2022 : getCurrentUtcTimestamp
 * @Updated 23 Settembre 2022 : String -> Date - Date -> String
 * @Updated 27 Ottobre 2022 : getCurrentRomeUtcTime UTC+2
 * @Updated 23 Agosto 2023 : getPreviousDate and getNextDate
 * 
 */
@Component
@Slf4j
public class DateConverter {
	
	public final static String DATETIME_FORMAT_IT = "dd/MM/yyyy'T'HH:mm:ss";
	public final static String DATETIME_FORMAT_EN = "yyyy-MM-dd'T'HH:mm:ss";
	public final static String DATE_FORMAT_IT = "dd/MM/yyyy";
	public final static String DATE_FORMAT_EN = "yyyy-MM-dd";
	
    public Date getCurrentUtcTime() {
    	
    	Date currentDate = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat localDateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        Date date = null;
        try {
			date = localDateFormat.parse( simpleDateFormat.format( currentDate ) );
		} catch (ParseException e) {
			log.error("ERRORE PARSEEXCEPTION: {}" + e.getMessage());
		}
        
        return date;
        
    }
    
    public Date getCurrentRomeUtcTime() {
    	
    	Date currentDate = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Europe/Rome"));
        SimpleDateFormat localDateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        Date date = null;
        try {
			date = localDateFormat.parse( simpleDateFormat.format( currentDate ) );
		} catch (ParseException e) {
			log.error("ERRORE PARSEEXCEPTION: {}" + e.getMessage());
		}
        
        return date;
        
    }
    
    public Timestamp getCurrentUtcTimestamp() {
    	
    	Date currentDate = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat localDateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        Date date = null;
        try {
			date = localDateFormat.parse( simpleDateFormat.format( currentDate ) );
		} catch (ParseException e) {
			log.error("ERRORE PARSEEXCEPTION: {}" + e.getMessage());
		}
        
        return new Timestamp( date.getTime());
        
    }
    
    public Date convertStringToDate(String dateStr, String dateFormat) {
    	
    	Date date = null;
    	
    	if ( null == dateStr ) return null;
    	if ( null == dateFormat ) return null;
    	
    	try {
			date = new SimpleDateFormat(dateFormat).parse( dateStr ); 
		} catch (ParseException e) {
			log.error("ERRORE PARSEEXCEPTION: {}" + e.getMessage());
		}
    	
    	return date;
    	
    }
    
    public String convertDateToString(Date date, String dateFormat) {
    	
    	String dateStr = null;
    	
    	if ( null == date ) return null;
    	if ( null == dateFormat ) return null;
    	
    	DateFormat df = new SimpleDateFormat(dateFormat);
    	
    	dateStr = df.format( date );
    	
    	return dateStr;
    	
    }
    
    /**
     * 
     * @param data
     * @param CALENDAR_FIELD: years(1), months(2), days(5), hours(10),minutes(12), seconds(13)
     * @param value
     * @return
     */
    public Date getPreviousDate(Date data, int CALENDAR_FIELD, int value) {
    	
      GregorianCalendar cal = new GregorianCalendar();
      
      cal.setTime(data);
      cal.set(CALENDAR_FIELD, cal.get(CALENDAR_FIELD) - value);
      
      return cal.getTime();
      
    }
    
    /**
     *
//     		log.info("DATA AGGIORNAMENTO - 1 SEC: {}", dateConverter.getPreviousDate(dateConverter.convertStringToDate( (String)map.get("dataAggiornamento"), DateConverter.DATETIME_FORMAT_EN ), 13, 1));
//    		distribuzioneDto.setDataAggiornamento( dateConverter.getPreviousDate(dateConverter.convertStringToDate( (String)map.get("dataAggiornamento"), DateConverter.DATETIME_FORMAT_EN ), 13, 1) );
//    		distribuzioneDto.setDataAttivazione(   dateConverter.getPreviousDate(dateConverter.convertStringToDate( (String)map.get("dataAttivazione"), DateConverter.DATETIME_FORMAT_EN ), 13, 1) );
//    		log.info("DATA AGGIORNAMENTO + 1 SEC: {}", dateConverter.getNextDate(dateConverter.convertStringToDate( (String)map.get("dataAggiornamento"), DateConverter.DATETIME_FORMAT_EN ), 13, 1));
//    		distribuzioneDto.setDataAggiornamento( dateConverter.getNextDate(dateConverter.convertStringToDate( (String)map.get("dataAggiornamento"), DateConverter.DATETIME_FORMAT_EN ), 13, 1) );
//    		distribuzioneDto.setDataAttivazione(   dateConverter.getNextDate(dateConverter.convertStringToDate( (String)map.get("dataAttivazione"), DateConverter.DATETIME_FORMAT_EN ), 13, 1) );
	 *
     */
    public Date getNextDate(Date data, int CALENDAR_FIELD, int value) {
    	
      return getPreviousDate(data, CALENDAR_FIELD, -value);
      
//      GregorianCalendar cal = new GregorianCalendar();
        
//        cal.setTime(data);
//        cal.set(CALENDAR_FIELD, cal.get(CALENDAR_FIELD) + value);
        
//        cal.add(Calendar.SECOND, value);
        
//        cal.add(Calendar.HOUR, 2);
        
//        return cal.getTime();
      
    }

}
