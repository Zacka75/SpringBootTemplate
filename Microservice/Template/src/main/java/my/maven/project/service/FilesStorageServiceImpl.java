package my.maven.project.service;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.util.FileSystemUtils;
import org.springframework.web.multipart.MultipartFile;

import my.maven.project.config.FileUploadConfig;
import my.maven.project.exception.FileNotFoundException;
import my.maven.project.exception.FileStorageException;

/**
 * 
 * @author Andrea
 * 
 * @created 01/12/2021
 *
 */
@Service
public class FilesStorageServiceImpl implements FilesStorageService {
	
	private Logger log = LoggerFactory.getLogger(FilesStorageServiceImpl.class);

	private final Path uploadPath;
	
	@Autowired
	public FilesStorageServiceImpl(FileUploadConfig templateConfig) {
		  this.uploadPath = Paths.get( templateConfig.getPath() )
                  .toAbsolutePath()
                  .normalize();
	}

	@Override
	@PostConstruct
	public void init() {
		
		try {
			if ( !uploadPath.getParent().toFile().exists() ) {
				Files.createDirectory( this.uploadPath.getParent() );
			}			
		} catch (IOException e) {
			throw new FileStorageException("Non è stato possibile creare la directory: " + uploadPath.getParent().toString());
		}
		
		try {
			if ( !uploadPath.toFile().exists() ) {
				Files.createDirectory( this.uploadPath );
			}
		} catch (IOException e) {
			throw new FileStorageException("Non è stato possibile creare la directory: " + uploadPath.toString());
		}
		
	}

	@Override
	public String save(String type, String id, MultipartFile file) throws IOException {
		
		String urlMultimedias = new String();
		
		log.info("uploadPath.toString(): {}", uploadPath.toString());
		
		Path typeUploadPath = Paths.get( uploadPath.toString() + "/" + type ).toAbsolutePath().normalize();
		
		if (!typeUploadPath.toFile().exists()) {
			Files.createDirectory( typeUploadPath );
			log.info("Creata dir: {}", typeUploadPath.toString());
		}
		
		log.info("typeUploadPath.toString(): {}", typeUploadPath.toString());
		
		Path idEventoTypeUploadPath = Paths.get( typeUploadPath.toString() + "/" + id ).toAbsolutePath().normalize();
		
		if (!idEventoTypeUploadPath.toFile().exists()) {
			Files.createDirectory( idEventoTypeUploadPath );
			log.info("Creata dir: {}", idEventoTypeUploadPath.toString());
		}
		
		String fileName = file.getOriginalFilename();
		
		try {
            
            Path dfile = idEventoTypeUploadPath.resolve(fileName);
			Files.copy(file.getInputStream(), dfile, StandardCopyOption.REPLACE_EXISTING);
			
			urlMultimedias = fileName;
			
		} catch (Exception e) {
			throw new FileStorageException("Errore nel salvataggio del file " + fileName + ": " + e.getMessage());
		}
		
		return urlMultimedias;
		
	}         

	@Override
	public Resource load(String filename) {
		
		log.info("INIZIO FilesStorageServiceImpl.load filename: {}", filename);
		
		try {
			Path file = uploadPath.resolve(filename);//.normalize();
			log.info("FilesStorageServiceImpl.load file: {}", file);
			Resource resource = new UrlResource(file.toUri());
			log.info("FilesStorageServiceImpl.load resource: {}", resource);

			if (resource.exists() || resource.isReadable()) {
				return resource;
			} else {
				throw new FileNotFoundException("Could not find the file!");
			}
		} catch (MalformedURLException e) {
			throw new FileNotFoundException("Could not download file: " + e.getMessage());
		}
	}

	@Override
	public void deleteAll() {
		FileSystemUtils.deleteRecursively(uploadPath.toFile());
	}

	@Override
	public Stream<Path> loadAll() {
		try {
			return Files.walk(this.uploadPath, 1).filter(path -> !path.equals(this.uploadPath)).map(this.uploadPath::relativize);
		} catch (IOException e) {
			throw new FileStorageException("Could not load the files!");
		}
	}
	
	@Override
	public List<String> listFromPath(String pathName) {
		
		Path filePath = uploadPath.resolve(pathName);//.normalize();
		
		log.info("FilesStorageServiceImpl.loadFromPath file: {}", filePath);
		
		try {
			Stream<Path> stream = Files.walk(filePath, FileVisitOption.FOLLOW_LINKS)
					                   .filter(path -> !path.equals(filePath))
//					                   .map(filePath::relativize);
//					                   .map(filePath.getFileName())
					                   .map(this::mappingFile)
					                   ;
			
			List<Path> stream2 = Files.walk(filePath, FileVisitOption.FOLLOW_LINKS)
//	                   .filter(path -> !path.equals(filePath))
					   .filter(Files::isRegularFile)
//	                   .map(filePath::relativize);
//	                   .map(filePath.getFileName())
//	                   .map(this::mappingFile)
					   .collect(Collectors.toList())
	                   ;
			
			List<File> stream3 = Files.walk(filePath, FileVisitOption.FOLLOW_LINKS)
//	                   .filter(path -> !path.equals(filePath))
					   .filter(Files::isRegularFile)
//	                   .map(filePath::relativize);
//	                   .map(filePath.getFileName())
//	                   .map(this::mappingFile)
					   .map(elem -> elem.toFile())
					   .collect(Collectors.toList())
	                   ;
			
			List<String> stream4 = Files.walk(filePath, FileVisitOption.FOLLOW_LINKS)
//	                   .filter(path -> !path.equals(filePath))
					   .filter(Files::isRegularFile)
//	                   .map(filePath::relativize);
//	                   .map(filePath.getFileName())
//	                   .map(this::mappingFile)
					   .map(elem -> elem.toFile().getName())
					   .collect(Collectors.toList())
	                   ;

			return stream4;
		} catch (IOException e) {
			throw new FileNotFoundException("Could not load the files!");
		}
		
	}
	
	private Path mappingFile(Path path) {
		return Paths.get( path.toFile().getName() )
//                .toAbsolutePath()
//                .normalize()
                ;
	}

//private Path search2(Path path) {
//       Path testPath = Paths.get("c:\\test");
//        LocalDateTime target = LocalDate.of(2016, 1, 1).atStartOfDay();
//        //finding files which were created before target date
//        Stream<Path> stream = Files.find(testPath, 100,
//                (path, basicFileAttributes) -> {
//                    try {
//                        LocalDateTime created = getCreationDateTime(basicFileAttributes);
//                        return created.isBefore(target);
//                    } catch (IOException e) {
//                        e.printStackTrace();
//                    }
//                    return false;
//                });
//
//        stream.forEach((p) -> {
//            System.out.println(p);
//            try {
//                BasicFileAttributes attr = Files.readAttributes(p,
//                        BasicFileAttributes.class);
//                System.out.println("date created :" + getCreationDateTime(attr));
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//        });
//    }

    public static LocalDateTime getCreationDateTime(BasicFileAttributes attr)
            throws IOException {

        return attr.creationTime()
                   .toInstant()
                   .atZone(ZoneId.systemDefault())
                   .toLocalDateTime();
    }

}
