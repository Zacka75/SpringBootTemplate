package my.maven.project.approvazioni.dto.configurazioni;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 10 Ottobre 2022
 * 
 */
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Componenti implements Serializable {

	private static final long serialVersionUID = 7888884131648087242L;

	private Long id;

	private Boolean audioStatus;

	private Long audioVolume;

	private String bthCfgDevname;

	private Boolean bthCfgVisible;

	private Boolean bthStatus;

	private Boolean cameraStatus;

	private Boolean gpsStatus;

	private Boolean navBarBack;

	private Boolean navBarHome;

	private Boolean navBarRecent;

	private Boolean nfcStatus;

	private Boolean notificationBar;

	private String wifiCfgPass;

	private String wifiCfgSsid;

	private Boolean wifiStatus;
	
	private Boolean screensaverStatus;
	
	private Integer blockscreenTimeout;
	
	private Long timezone;
	
	private Long locale;

}