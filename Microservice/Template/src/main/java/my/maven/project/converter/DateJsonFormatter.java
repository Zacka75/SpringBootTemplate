package my.maven.project.converter;

import java.util.Date;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;

import java.lang.reflect.Type;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 12 Agosto 2022
 * 
 */
public class DateJsonFormatter implements JsonDeserializer<Date>, JsonSerializer<Date> {
	
	DateConverter dateConverter = new DateConverter();

    @Override
    public Date deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
    	
//        LocalDateTime localDateTime = LocalDateTime.parse(json.getAsString(), DateTimeFormatter.ISO_DATE_TIME);
//
//        return Date.from(localDateTime.atZone(ZoneOffset.systemDefault()).toInstant());
        
        return dateConverter.convertStringToDate(json.getAsString(), DateConverter.DATE_FORMAT_EN);
        
//        return new DateTime(json.getAsJsonPrimitive().getAsString());
    }

	@Override
	public JsonElement serialize(Date src, Type typeOfSrc, JsonSerializationContext context) throws JsonParseException {

		return new JsonPrimitive(src.toString());
//		return new JsonPrimitive(dateFormat.format(date));
	}
	
}