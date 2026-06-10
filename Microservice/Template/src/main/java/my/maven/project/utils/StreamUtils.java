package my.maven.project.utils;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

import org.springframework.stereotype.Component;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 08 Novembre 2022
 * 
 * org.springframework.util.StreamUtils
 * org.springframework.data.util.StreamUtils
 *
 * File file = multipartFile.getResource().getFile();// java.io.FileNotFoundException: MultipartFile resource [file] cannot be resolved to absolute file path
 * InputStream inputStream = multipartFile.getResource().getInputStream(); // OK
 *   
 * file.toURL().openStream() E' DEPRECATA
 * 
 */
@Component
public class StreamUtils {
	
	public static byte[] getFileBytes(InputStream ios) throws IOException {
		ByteArrayOutputStream ous = null;
		try {
			byte[] buffer = new byte[4096];
			ous = new ByteArrayOutputStream();
			int read = 0;
			while ((read = ios.read(buffer)) != -1)
				ous.write(buffer, 0, read);
		} finally {
			try {
				if (ous != null)
					ous.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
			try {
				if (ios != null)
					ios.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		return ous.toByteArray();
	}
	
	public byte[] getFileBytes(File file) throws IOException {
		ByteArrayOutputStream ous = null;
		InputStream ios = null;
		try {
			byte[] buffer = new byte[4096];
			ous = new ByteArrayOutputStream();
			ios = new FileInputStream(file);
			int read = 0;
			while ((read = ios.read(buffer)) != -1)
				ous.write(buffer, 0, read);
		} finally {
			try {
				if (ous != null)
					ous.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
			try {
				if (ios != null)
					ios.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		return ous.toByteArray();
	}

	public static byte[] readBytes(InputStream inputStream) throws IOException {
		try {
			byte[] buffer = new byte[32 * 1024];
			int bufferSize = 0;
			for (;;) {
				int read = inputStream.read(buffer, bufferSize, buffer.length - bufferSize);
				if (read == -1) {
					return Arrays.copyOf(buffer, bufferSize);
				}
				bufferSize += read;
				if (bufferSize == buffer.length) {
					buffer = Arrays.copyOf(buffer, bufferSize * 2);
				}
			}
		}
		finally {
			try {
				if (inputStream != null)
					inputStream.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
			try {
				if (inputStream != null)
					inputStream.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
	
	public byte[] readBytes(File file) throws IOException {
		InputStream inputStream = null;
		try {
			inputStream = new FileInputStream(file);
			byte[] buffer = new byte[32 * 1024];
			int bufferSize = 0;
			for (;;) {
				int read = inputStream.read(buffer, bufferSize, buffer.length - bufferSize);
				if (read == -1) {
					return Arrays.copyOf(buffer, bufferSize);
				}
				bufferSize += read;
				if (bufferSize == buffer.length) {
					buffer = Arrays.copyOf(buffer, bufferSize * 2);
				}
			}
		}
		finally {
			try {
				if (inputStream != null)
					inputStream.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
			try {
				if (inputStream != null)
					inputStream.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
	
	public static byte[] copyToByteArray( InputStream inputStream ) {
		
		try {
			return org.springframework.util.StreamUtils.copyToByteArray(inputStream);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
		
	}
	
	public static InputStream convertFileToInputStream( File file ) throws FileNotFoundException {
		return new FileInputStream( file );
	}
	
	public static FileInputStream convertFileToFileInputStream( File file ) throws FileNotFoundException {
		return new FileInputStream( file );
	}
	
	public static InputStream convertFileToInputStream( String file ) throws FileNotFoundException {
		return new FileInputStream( file );
	}
	
	public static FileInputStream convertFileToFileInputStream( String file ) throws FileNotFoundException {
		return new FileInputStream( file );
	}
	
	/**
	 * RECUPERA FILE DA src/main(test)/resources
	 */
	public static InputStream convertResourcesFileToInputStream( String filename ) {
		return ClassLoader.getSystemResourceAsStream("file.txt");
	}
	
	public static String getFilePath(String filename) {
		return new File(filename).getAbsolutePath();
	}
	
	public static void writeFile(InputStream inputStream, String filePath) throws IOException {
        
        int inByte;
        FileOutputStream fos = new FileOutputStream(new File(filePath));
        while((inByte = inputStream.read()) != -1)
             fos.write(inByte);
        inputStream.close();
        fos.close();
        
	}
	
	public static void writeFileBuffered(InputStream inputStream, String filePath) throws IOException {
		
        int inByte;
        BufferedInputStream bis = new BufferedInputStream( inputStream );
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(new File(filePath)));
        while((inByte = bis.read()) != -1) bos.write(inByte);
        bis.close();
        bos.close();
		
	}

}
