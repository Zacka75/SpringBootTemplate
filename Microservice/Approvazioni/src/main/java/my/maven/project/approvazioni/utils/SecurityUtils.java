package my.maven.project.approvazioni.utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.springframework.stereotype.Component;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 28 Ottobre 2022
 * 
 * 1) Encode byte[] -> String in java.util.Base64 format
 * 2) Decode String -> byte[] in java.util.Base64 format
 * 3) Encode File -> String in java.util.Base64 format
 * 4) Decode String -> File in java.util.Base64 format
 * 
 */
@Component
public class SecurityUtils {
	
    public String encodeBase64( byte[] bytearray ) {
    	
    	return java.util.Base64.getEncoder().encodeToString( bytearray );
    	
    }
    
    public byte[] decodeBase64( String encodedString ) {

    	return java.util.Base64.getDecoder().decode( encodedString );
    	
    }
    
    public String encodeFileBase64( File decodedFile ) throws IOException {
    	
    	byte[] fileContent = FileUtils.readFileToByteArray( decodedFile );
    	
    	return java.util.Base64.getEncoder().encodeToString(fileContent);
    	
    }
    
    public File decodeFileBase64( String encodedString, String outputFileName ) throws IOException {

    	File decodedFile = new File(outputFileName);
    	
    	byte[] decodedBytes = java.util.Base64.getDecoder().decode(encodedString);
    	FileUtils.writeByteArrayToFile( decodedFile, decodedBytes);
    	
    	return decodedFile;
    	
    }

}
