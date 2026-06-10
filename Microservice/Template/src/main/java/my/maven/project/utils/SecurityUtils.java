package my.maven.project.utils;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.xml.bind.DatatypeConverter;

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
 * 5) DA INSERIRE: packageInfo.setMd5( DigestUtils.md5Hex( file ) ); // Md5PasswordEncoder enc = new Md5PasswordEncoder();
 * 
 * 
 * As MD5 is a one-way hash, so you cannot decode it; the salt can contain any characters
 * MD5 is a hashing algorithm. A hashing algorithm is (or should be) a one-way algorithm.
 * you can create the hash value and compare it with the one you saved
 * 
 * ERRORI:
 * 1) java.security.InvalidKeyException: Illegal key size -> Cambiata JDK da 1.8.151 a 1.8.162 sembrerebbe un bug
 * 2) javax.crypto.BadPaddingException: Given final block not properly padded -> Cambiato in EseguiDifferiti.java l'algoritmo da PBEWithMD5AndTripleDES a PBEWithMD5AndDES
 *
 *java.security.InvalidKeyException: Illegal key size
 *	at javax.crypto.Cipher.checkCryptoPerm(Cipher.java:1039)
 *	at javax.crypto.Cipher.implInit(Cipher.java:805)
 *	at javax.crypto.Cipher.chooseProvider(Cipher.java:864)
 *	at javax.crypto.Cipher.init(Cipher.java:1396)
 *	at javax.crypto.Cipher.init(Cipher.java:1327)
 *	at tim.msp.util.Crypto.InitEncrypterPBE(Crypto.java:128)
 *	at tim.msp.differiti.client.EseguiDifferiti.<init>(EseguiDifferiti.java:112)
 *	at tim.msp.differiti.client.EseguiDifferiti.main(EseguiDifferiti.java:263)
 * java.lang.IllegalStateException: Cipher not initialized
 *	at javax.crypto.Cipher.checkCipherState(Cipher.java:1750)
 *	at javax.crypto.Cipher.doFinal(Cipher.java:2157)
 *	at tim.msp.util.Crypto.decrypt(Crypto.java:259)
 *	at tim.msp.differiti.client.EseguiDifferiti.<init>(EseguiDifferiti.java:113)
 *	at tim.msp.differiti.client.EseguiDifferiti.main(EseguiDifferiti.java:263)
 *	errore in Invalid Key nella classe Crypto
 *	- decommentato la riga crypto.policy=unlimited in ./jre/lib/security/java.security:
 *
 * javax.crypto.BadPaddingException: Given final block not properly padded
 *	at com.sun.crypto.provider.CipherCore.doFinal(CipherCore.java:991)
 *	at com.sun.crypto.provider.CipherCore.doFinal(CipherCore.java:847)
 *	at com.sun.crypto.provider.PBES1Core.doFinal(PBES1Core.java:416)
 *	at com.sun.crypto.provider.PBEWithMD5AndTripleDESCipher.engineDoFinal(PBEWithMD5AndTripleDESCipher.java:326)
 *	at javax.crypto.Cipher.doFinal(Cipher.java:2165)
 *	at tim.msp.util.Crypto.decrypt(Crypto.java:259)
 *	at tim.msp.differiti.client.EseguiDifferiti.<init>(EseguiDifferiti.java:113)
 *	at tim.msp.differiti.client.EseguiDifferiti.main(EseguiDifferiti.java:263)
 *	Impossibile ottenere una connessione con il server remoto [T3://10.166.22.51:7105].
 *	javax.naming.AuthenticationException: User failed to be authenticated. [Root exception is java.lang.SecurityException: User failed to be authenticated.]
 *
 *	Ricommentata riga e copiati in ./jre/lib/security/ i due jar di UnlimitedJCE-JKD8: stesso errore
 *	Cancellari jar e copiati quelli dentro ./jre/lib/security/limited: stesso errore
 *	Cancellari jar e copiati quelli dentro ./jre/lib/security/unlimited: secondo errore
 *	Tentato metodo anselmo(https://stackoverflow.com/questions/36298394/java-invalidalgorithmparameterexception-prime-size-must-be-multiple-of-64#) che ti fa
 *	scaricare due jar da https://www.bouncycastle.org/latest_releases.html: stesso primo errore
 *	REVERTATO TUTTO, cancellati jar precedenti, tolta riga di security.provider_2 e ripristinata stessa riga di default e decommentata crypto.policy:
 *	sempre lo stesso errore: javax.crypto.BadPaddingException: Given final block not properly padded
 *	
 *	Alla fine ri-commentata crypto.policy ed eseguita modifica software nella classe EseguiDifferiti.java cambiando l'algoritmo da PBEWithMD5AndTripleDES a PBEWithMD5AndDES : OK (E' come se mancasse l'algoritmo TripleDES in Java 8)
 *	
 *	java -version: 1.8.0.131 -> ERRORE: Invalid key length: 48 bytes (DES)
 *	java -version: 1.8.0.271 -> ERRORE: java.security.InvalidKeyException: Wrong key size (DES)
 *	
 *	PBE: Password-Based Encryption -> PBEWith<digest>And<encryption>
 *	https://docs.oracle.com/javase/10/docs/specs/security/standard-names.html#:~:text=Also%20known%20as%20the%20Rijndael,be%20128%2C%20192%20or%20256.
 *	https://www.java.com/en/configure_crypto.html
 *	
 *	DHE-RSA-AES256-GCM-SHA384
 *	DHE-RSA-AES256-SHA256
 *	DHE-RSA-AES256-SHA
 *	AES256-GCM-SHA384
 *	AES256-SHA256
 *	AES256-SHA
 *	DHE-RSA-AES128-GCM-SHA256
 *	DHE-RSA-AES128-SHA256
 *	DHE-RSA-AES128-SHA
 *	AES128-GCM-SHA256
 *	AES128-SHA256
 *	AES128-SHA
 *
 */
@Component
public class SecurityUtils {

	public final static String MD5 = "MD5"; 
	public final static String SHA1 = "SHA-1";
	public final static String SHA256 = "SHA-256";
	
	public final static String ALGORITHM_AES_ECB_NOPADDING = "AES/ECB/NoPadding";
	public final static String ALGORITHM_AES_GCM_NOPADDING = "AES/GCM/NoPadding";
	public final static String ALGORITHM_AES_CTR_NOPADDING = "AES/CTR/NoPadding";
	public final static String ALGORITHM_AES_CFB128_PKCS5PADDING = "AES/CFB128/PKCS5Padding";
	public final static String ALGORITHM_AES_CBC_PKCS5PADDING = "AES/CBC/PKCS5Padding"; // 256 - 512 forse
	public final static String ALGORITHM_AES_CBC_PKCS7PADDING = "AES/CBC/PKCS7Padding";
	public final static String ALGORITHM_PBKDF2_WITHHMAC_SHA256 = "PBKDF2WithHmacSHA256";
	public final static String ALGORITHM_DES_CBC_PKCS5PADDING = "DES/CBC/PKCS5Padding";
	public final static String ALGORITHM_DES_EBC_PKCS5PADDING = "DES/ECB/PKCS5Padding";
	public final static String ALGORITHM_AES = "AES";
	public final static String ALGORITHM_AES_256 = "AES-256";
	public final static String ALGORITHM_SHA_384 = "SHA-384";
	public final static String ALGORITHM_DES = "DES";
	public final static String ALGORITHM_3DES = "TripleDES";
	public final static String ALGORITHM_PBE = "PBEWithMD5AndTripleDES";
	
	public final static String ALGORITHM_DESEDE = "DESede";
	public final static String ALGORITHM_DESEDE_EBC_NOPADDING = "DESede/ECB/NoPadding";
	public final static byte[] bDESKey = new byte[] {(byte) 0xA0, (byte) 0xA1, (byte) 0xA2, (byte) 0xA3, (byte) 0xA4, (byte) 0xA5, (byte) 0xA6, (byte) 0xA7,
            (byte) 0xA8, (byte) 0xA9, (byte) 0xAA, (byte) 0xAB, (byte) 0xAC, (byte) 0xAD, (byte) 0xAE, (byte) 0xAF,
            (byte) 0xA0, (byte) 0xA1, (byte) 0xA2, (byte) 0xA3, (byte) 0xA4, (byte) 0xA5, (byte) 0xA6, (byte) 0xA7}; //add 8 first byte at the end
	
	public final static String ALGORITHM_SHA256_DSA = "SHA256withDSA"; // DSA keys with sizes up to 2048 bits
	
    public String encodeBase64( byte[] bytearray ) {
    	
    	return java.util.Base64.getEncoder().encodeToString( bytearray );
//    	String encodedString2 = org.apache.commons.codec.binary.Base64.getEncoder().encodeToString( iconArray );
//    	String encodedString3 = org.apache.tomcat.util.codec.binary.Base64.getEncoder().encodeToString( iconArray );
//    	String encodedString4 = org.bouncycastle.util.encoders.Base64.getEncoder().encodeToString( iconArray );
//    	String encodedString5 = org.keycloak.common.util.Base64.getEncoder().encodeToString( iconArray );
//    	String encodedString6 = org.springframework.security.crypto.codec.Base64.getEncoder().encodeToString( iconArray );
    	
    }
    
    public byte[] decodeBase64( String encodedString ) {

    	return java.util.Base64.getDecoder().decode( encodedString );
    	
//    	return org.apache.commons.codec.binary.Base64.decodeBase64( encodedString.getBytes( StandardCharsets.UTF_8 ));
    	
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
    
    public String hashOf(byte[] bytes) {
        try {
            // Create SHA256 Hash
            MessageDigest digest = java.security.MessageDigest.getInstance("SHA-256");
            digest.update(bytes);
            byte[] messageDigest = digest.digest();
            // Create Hex String
            String myHash = DatatypeConverter.printHexBinary(messageDigest).toUpperCase();
            // OPPURE
            StringBuffer hexString = new StringBuffer();
            for (int i = 0; i < messageDigest.length; i++)
                hexString.append(Integer.toHexString(0xFF & messageDigest[i]));
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
//            log.error("ERRORE DURANTE L'HASH DELLA PASSWORD: {}", e);
        }
        return "";
    }
    
    public String md5(byte[] bytes) {
    	return org.apache.commons.codec.digest.DigestUtils.md5Hex( bytes );
    }
    
    public String encryptDESOK( String text, String algorithm, String algorithmKey, String chiave ) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, UnsupportedEncodingException, IllegalBlockSizeException, BadPaddingException, InvalidAlgorithmParameterException {
    	
//    	SecretKey secretKey = (KeyGenerator.getInstance( algorithm )).generateKey();
//    	SecretKey secretKey = new SecretKeySpec( chiave.getBytes("UTF8"), algorithmKey ); 
    	SecretKey secretKey1 = new SecretKeySpec( bDESKey, algorithmKey );
    	
    	KeyGenerator gen = KeyGenerator.getInstance(algorithmKey);//("AES/CTR/PKCS5PADDING"); // NoSuchAlgorithmException: AES/CTR/PKCS5PADDING KeyGenerator not available
//    	gen.init(168);// OK //DESEDE: (256); // InvalidParameterException: Wrong keysize: must be equal to 112 or 168
    	gen.init(168, new SecureRandom() );// OK
    	SecretKey secretKey = gen.generateKey();
    	
//    	byte[] randomKeyBytes = new byte[256];
//    	SecureRandom random = new SecureRandom();
//        random.nextBytes(randomKeyBytes);
//        SecretKey secretKey = new SecretKeySpec(randomKeyBytes, algorithmKey);
    	
    	Cipher cipher = Cipher.getInstance( algorithm );
    	
//    	byte iv[] = cipher.getIV(); 
//    	IvParameterSpec dps = new IvParameterSpec(iv);
    	
    	cipher.init( Cipher.ENCRYPT_MODE, secretKey );//, dps);
    	
    	byte[] rawKey = secretKey.getEncoded();
    	
    	byte[] utf8Text = text.getBytes("UTF8");
//    	byte[] utf8Text = addZeroPadding( text.getBytes() );
    	
    	byte[] encrypt = cipher.doFinal( utf8Text );
    	
    	return encrypt.toString(); // DESede(168): [B@388bb4ce,[B@564fabc8,[B@36bc55de - DESede(112): [B@3acf87a2
    	
    }
    
    public String encryptOLD( String text, String algorithm, String algorithmKey, String chiave ) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, UnsupportedEncodingException, IllegalBlockSizeException, BadPaddingException, InvalidAlgorithmParameterException {
    	
//    	SecretKey secretKey = (KeyGenerator.getInstance( algorithm )).generateKey();
//    	SecretKey secretKey = new SecretKeySpec( chiave.getBytes("UTF8"), algorithmKey ); 
//    	SecretKey secretKey1 = new SecretKeySpec( java.util.Base64.getDecoder().decode( chiave  ), algorithmKey );
    	SecretKey secretKey = new SecretKeySpec( bDESKey, algorithmKey );
    	
    	KeyGenerator gen = KeyGenerator.getInstance(algorithmKey);//("AES/CTR/PKCS5PADDING"); // NoSuchAlgorithmException: AES/CTR/PKCS5PADDING KeyGenerator not available
//    	gen.init(256);//DESEDE: (256); // InvalidParameterException: Wrong keysize: must be equal to 112 or 168
//    	gen.init(512);// AES(256): Illegal key size or default parameters - AES(112): Invalid AES key length: 14 bytes - AES(168): Invalid AES key length: 21 bytes - AES(512): Invalid AES key length: 64 bytes
    	gen.init( 256, new SecureRandom() );
    	SecretKey secretKey1 = gen.generateKey();
    	
//    	byte[] randomKeyBytes = new byte[256];
//    	SecureRandom random = new SecureRandom();
//        random.nextBytes(randomKeyBytes);
//        SecretKey secretKey = new SecretKeySpec(randomKeyBytes, algorithmKey);
    	
    	Cipher cipher = Cipher.getInstance( algorithm );
    	
    	byte iv[] = new byte[16]; //cipher.getIV(); 
    	new SecureRandom().nextBytes(iv);
    	IvParameterSpec dps = new IvParameterSpec( iv );//( java.util.Base64.getDecoder().decode( iv ) );// Illegal base64 character -3d
    	
    	cipher.init( Cipher.ENCRYPT_MODE, secretKey);//, dps);
    	
    	byte[] rawKey = secretKey.getEncoded();
    	
    	byte[] utf8Text = text.getBytes(StandardCharsets.UTF_8);
//    	byte[] utf8Text = addZeroPadding( text.getBytes() );
    	
    	byte[] encrypt = cipher.doFinal( utf8Text );
    	
    	return encrypt.toString(); // DESede(168): [B@388bb4ce - DESede(112): [B@3acf87a2
    	
    }
    
    public String decrypt1( String encryptText, String algorithm, String chiave ) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, UnsupportedEncodingException, IllegalBlockSizeException, BadPaddingException {
    	
    	SecretKey secretKey = (KeyGenerator.getInstance( algorithm )).generateKey();
    	
    	Cipher cipher = Cipher.getInstance( algorithm );
    	cipher.init( Cipher.DECRYPT_MODE, secretKey);
    	
    	byte[] rawKey = secretKey.getEncoded();
    	
    	byte[] utf8Text = encryptText.getBytes("UTF8");
    	
    	byte[] decrypt = cipher.doFinal( utf8Text );
    	
//    	byte[] decrypt = removeZeroPadding( decrypt );
    	
    	return new String( decrypt, "UTF8" );
    	
    }
    
//	private static SecretKey SECRETKEY; 
//	private static IvParameterSpec IV; 
	
	public String encrypt( String text, String algorithm, String chiave, String iv) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, UnsupportedEncodingException, IllegalBlockSizeException, BadPaddingException, InvalidAlgorithmParameterException {
	    	
		    /*String algorithmKey,*/
		
//	    	SecretKey secretKey = (KeyGenerator.getInstance( algorithm )).generateKey();
//	    	SecretKey secretKey = new SecretKeySpec( chiave.getBytes("UTF8"), algorithmKey ); 
//	    	SecretKey secretKey1 = new SecretKeySpec( java.util.Base64.getDecoder().decode( chiave  ), algorithmKey );
	    	//SecretKey secretKey = new SecretKeySpec( bDESKey, algorithmKey );
	    	
	    	//KeyGenerator gen = KeyGenerator.getInstance(algorithmKey);//("AES/CTR/PKCS5PADDING"); // NoSuchAlgorithmException: AES/CTR/PKCS5PADDING KeyGenerator not available
//	    	gen.init(256);//DESEDE: (256); // InvalidParameterException: Wrong keysize: must be equal to 112 or 168
//	    	gen.init(512);// AES(256): Illegal key size or default parameters - AES(112): Invalid AES key length: 14 bytes - AES(168): Invalid AES key length: 21 bytes - AES(512): Invalid AES key length: 64 bytes
	    	//gen.init( 256, new SecureRandom() );
	    	//SecretKey secretKey1 = gen.generateKey();
	    	
//	    	byte[] randomKeyBytes = new byte[256];
//	    	SecureRandom random = new SecureRandom();
//	        random.nextBytes(randomKeyBytes);
//	        SecretKey secretKey = new SecretKeySpec(randomKeyBytes, algorithmKey);
		
		SecretKey SECRETKEY = new SecretKeySpec( java.util.Base64.getDecoder().decode( chiave ), "AES" );
		IvParameterSpec IV = new IvParameterSpec( java.util.Base64.getDecoder().decode( iv ) );
    	
    	Cipher cipher = Cipher.getInstance( algorithm );
	    	
    	//byte iv[] = new byte[16]; //cipher.getIV(); 
    	//new SecureRandom().nextBytes(iv);
    	//IvParameterSpec dps = new IvParameterSpec( iv );//( java.util.Base64.getDecoder().decode( iv ) );// Illegal base64 character -3d
	    	
    	cipher.init( Cipher.ENCRYPT_MODE, SECRETKEY, IV);//, dps);
	    	
	    //byte[] rawKey = secretKey.getEncoded();
	    	
    	byte[] utf8Text = text.getBytes(StandardCharsets.UTF_8);
//	    byte[] utf8Text = addZeroPadding( text.getBytes() );
	    	
    	byte[] encrypt = cipher.doFinal( utf8Text );
	    	
    	return java.util.Base64.getEncoder().encodeToString(encrypt); // DESede(168): [B@388bb4ce - DESede(112): [B@3acf87a2
    	
    }
	    
	public String decrypt( String encryptText, String algorithm, String chiave, String iv ) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, UnsupportedEncodingException, IllegalBlockSizeException, BadPaddingException, InvalidAlgorithmParameterException {
	    	
	    //SecretKey secretKey = (KeyGenerator.getInstance( algorithm )).generateKey();
	    	
		SecretKey SECRETKEY = new SecretKeySpec( java.util.Base64.getDecoder().decode( chiave ), "AES" );
		IvParameterSpec IV = new IvParameterSpec( java.util.Base64.getDecoder().decode( iv ) );
    	
    	Cipher cipher = Cipher.getInstance( algorithm );
    	cipher.init( Cipher.DECRYPT_MODE, SECRETKEY, IV);
	    	
	    //byte[] rawKey = secretKey.getEncoded();
	    	
    	byte[] utf8Text = java.util.Base64.getDecoder().decode(encryptText);
	    	
    	byte[] decrypt = cipher.doFinal( utf8Text );
	    	
//	    byte[] decrypt = removeZeroPadding( decrypt );
	    	
    	return new String(decrypt);
    	
    }
    
    private byte[] addZeroPadding(byte[] clear) {
		int ltoAdd = 16 - clear.length % 16;
		byte[] clear2 = new byte[clear.length + ltoAdd];
		System.arraycopy(clear, 0, clear2, 0, clear.length);
		return clear2;
	}

	private byte[] removeZeroPadding(byte[] decrypted) {
		int i = decrypted.length - 1;
		for (; i >= 0; i--)
		{
			if (decrypted[i] != 0)
				break;
		}
		byte[] res = new byte[i + 1];
		System.arraycopy(decrypted, 0, res, 0, i + 1);
		return res;
	}
	
	public static void main2(String[] args) {

    	try {
        	String strDESKey = DatatypeConverter.printHexBinary(bDESKey).toUpperCase();// A0A1A2A3A4A5A6A7A8A9AAABACADAEAFA0A1A2A3A4A5A6A7
        	
        	StringBuffer hexString = new StringBuffer();
            for (int i = 0; i < bDESKey.length; i++)
                hexString.append(Integer.toHexString(0xFF & bDESKey[i]));
            String strDESKey1 =  hexString.toString();
            
//            log.info("strDESKey", strDESKey);
        	
        	//bDESKey: [-96, -95, -94, -93, -92, -91, -90, -89, -88, -87, -86, -85, -84, -83, -82, -81, -96, -95, -94, -93, -92, -91, -90, -89]
        	//[65, 48, 65, 49, 65, 50, 65, 51, 65, 52, 65, 53, 65, 54, 65, 55, 65, 56, 65, 57, 65, 65, 65, 66, 65, 67, 65, 68, 65, 69, 65, 70, 65, 48, 65, 49, 65, 50, 65, 51, 65, 52, 65, 53, 65, 54, 65, 55]
        	
//			new SecurityUtils().encryptDESOK("Testo da cifrare", SecurityUtils.ALGORITHM_DESEDE_EBC_NOPADDING, SecurityUtils.ALGORITHM_DESEDE, strDESKey );//"0123456789abcdef0123456789abcdef0123456789abcdef");//"ppb6y9Ms0eLlAzJsNK6sRnfkF5oATF5O");
//			new SecurityUtils().encrypt("Testo da cifrare", SecurityUtils.ALGORITHM_AES_CBC_PKCS5PADDING, SecurityUtils.ALGORITHM_AES, "8M74eF9eVAqn/csM2ZuGZnXeIrYQb3IlNw+45fgboYs=" ); // GIA E' IN BASE 64
			
            
//			Properties securityProperties = new Properties();
//			InputStream input = new FileInputStream("./security.properties");
//
//			securityProperties.load(input);
//
//    		SECRETKEY = new SecretKeySpec( java.util.Base64.getDecoder().decode(securityProperties.getProperty("secretKey")), "AES" );
//    		IV = new IvParameterSpec( java.util.Base64.getDecoder().decode(securityProperties.getProperty("initVector")) );

//    		SECRETKEY = new SecretKeySpec( java.util.Base64.getDecoder().decode("ug4QM2wKqEwA2cYP+01IRtCpldXfdAyS+1zrbKAMIhQ\="), "AES" );
//    		IV = new IvParameterSpec( java.util.Base64.getDecoder().decode("CKzab2ZiOwzUKK83vIRsWQ\=\=") );
    		
			String text = "Testo da cifrare";
			System.out.println("Prima: " + text);
			String resEncryption = new SecurityUtils().encrypt(text, SecurityUtils.ALGORITHM_AES_CBC_PKCS5PADDING, "8M74eF9eVAqn/csM2ZuGZnXeIrYQb3IlNw+45fgboYs=", null ); // GIA E' IN BASE 64
			System.out.println("Cifrato: " + resEncryption);
			String resDecryption = new SecurityUtils().decrypt(resEncryption, SecurityUtils.ALGORITHM_AES_CBC_PKCS5PADDING, "8M74eF9eVAqn/csM2ZuGZnXeIrYQb3IlNw+45fgboYs=", null);
			System.out.println("Dopo: " + resDecryption);
			
		} catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException | UnsupportedEncodingException
				| IllegalBlockSizeException | BadPaddingException | InvalidAlgorithmParameterException e) {
//			log.error("ERRORE IN ENCRYPT DEL MD5: {}", e);
		}
	}

}
