package my.maven.project.service;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.util.FileSystemUtils;
//import org.springframework.web.multipart.MultipartFile;

import my.maven.project.exception.FileNotFoundException;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 15 Dicembre 2021
 * @Update 05 Maggio 2022
 * 
 */
@Service
public class FilesStorageServiceImpl2 /*implements FilesStorageService*/ {
	
	private Logger log = LoggerFactory.getLogger(FilesStorageServiceImpl2.class);       

//	@Override
	public Resource load(String filename) {
		
		log.info("INIZIO FilesStorageServiceImpl.load filename: {}", filename);
		
		try {
			
			Path file = Paths.get(filename)         
					.toAbsolutePath()
			        .normalize();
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
	
//	@Override
	public List<Path> searchByFilename(String pathName, String fileToSearch) {
		
		log.info("INIZIO FilesStorageServiceImpl.searchByFilename filename: {} {}", pathName, fileToSearch);
		
		List<Path> pathWithFile = new ArrayList<Path>();
		
		Path path = Paths.get(pathName)         
				.toAbsolutePath()
		        .normalize();
		
		Stream<Path> streamPath = null;
		
		try {
			streamPath = Files.find( 
					path, Integer.MAX_VALUE, (p, basicFileAttributes) -> 
						p.getFileName().toString().equalsIgnoreCase( fileToSearch )
			);
		} catch (IOException e) {
			log.error("EXCEPTION: {}" + e);
		}
		
		pathWithFile = streamPath.collect( Collectors.toList() );
		
		log.info("FilesStorageServiceImpl.searchByFilename pathWithFile: {}", pathWithFile);
		
		return pathWithFile;
		
	}
	
//	@Override
	public TreeMap<Long, Path> searchByFilenameOrderBySize(String pathName, String parent, String fileToSearch) {
		
		log.info("INIZIO FilesStorageServiceImpl.searchByFilenameOrderBySize pathName: {} - parent: {} - fileToSearch: {}", pathName, parent, fileToSearch);
		
		Path path = Paths.get(pathName)         
				.toAbsolutePath()
		        .normalize();
		
		TreeMap<Long, Path> mapPath = new TreeMap<Long, Path>();
		
		Stream<Path> streamPath = null;
		
//		try {
//			streamPath = Files.find( 
//					path, Integer.MAX_VALUE, (p, basicFileAttributes) -> {
////						if ( Files.isDirectory(p) || !Files.isReadable(p) ) { // SE DIRECTORY O NON HA PERMESSI DI LETTURA
////							return false;
////						}
//						return p.getFileName().toString().equalsIgnoreCase( fileToSearch );
////						if ( p.getFileName().toString().equalsIgnoreCase( fileToSearch ) ) {
////							try {
////								mapPath.put( Files.size(p), p );
////							} catch (IOException e) {
////								log.error("EXCEPTION FilesStorageServiceImpl.searchByFilenameOrderBySize: {}" + e);
////							}
////						}
////						return false;
//					}
//			);
//		} catch (IOException e) {
//			log.error("EXCEPTION FilesStorageServiceImpl.searchByFilenameOrderBySize: {}" + e);
//		}
		
//        List<Path> result;
//        try (Stream<Path> pathStream = Files.find(path, Integer.MAX_VALUE,
//                (p, basicFileAttributes) -> {
//                    try {
//                        if (Files.isDirectory(p)) {   // ignore directory
//                            return false;
//                        }
//                        return Files.size(p) >= 100/*fileSize*/;
//                    } catch (IOException e) {
//                        System.err.println("Unable to get the file size of path : " + path);
//                    }
//                    return false;
//                }
//
//        )) {
//            result = pathStream.collect(Collectors.toList());
//        } catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
		try {
			streamPath = Files.find( path, Integer.MAX_VALUE, 
					(p, basicFileAttributes) -> 
						p.getFileName().toString().equalsIgnoreCase( fileToSearch ) 
						&& p.getParent().getFileName().toString().startsWith( parent ) //("mipmap")
			);
		} catch (IOException e) {
			log.error("EXCEPTION: {}" + e);
		}
		
		List<Path> pathWithFile = streamPath.collect( Collectors.toList() );
		
		pathWithFile.stream().forEach( elem -> {
			try {
				mapPath.put( Files.size(elem), elem ) ;
			} catch (IOException e) {
				log.error("EXCEPTION: {}" + e);
			}
		} );
		
		log.info("FilesStorageServiceImpl.searchByFilenameOrderBySize mapPath: {}", mapPath);
		
		log.info("FilesStorageServiceImpl.searchByFilenameOrderBySize lastEntry: {}", mapPath.lastEntry().getValue().toString());
		
		return mapPath;
		
	}
	
//    public static List<Path> findByLastModifiedTime(Path path, Instant instant)
//            throws IOException {
//
//        List<Path> result;
//        try (Stream<Path> pathStream = Files.find(path,
//                Integer.MAX_VALUE,
//                (p, basicFileAttributes) -> {
//
//                    if(Files.isDirectory(p) || !Files.isReadable(p)){
//                        return false;
//                    }
//
//                    FileTime fileTime = basicFileAttributes.lastModifiedTime();
//                    // negative if less, positive if greater
//                    // 1 means fileTime equals or after the provided instant argument
//                    // -1 means fileTime before the provided instant argument
//                    int i = fileTime.toInstant().compareTo(instant);
//                    return i > 0;
//                }
//
//        )) {
//            result = pathStream.collect(Collectors.toList());
//        }
//        return result;
//
//    }
	
//	@Override
	public boolean delete(String filename, int deep) {
		
		log.info("INIZIO FilesStorageServiceImpl.delete filename: {}", filename);
		
		Path path = Paths.get(filename)         
				.toAbsolutePath()
		        .normalize();
		
		boolean ctrl = false;
		
		Path pathDeep = searchRecursivePath( path, deep );
		
		try {
			ctrl = FileSystemUtils.deleteRecursively( pathDeep );
		} catch (IOException e) {
			log.error("EXCEPTION: {}" + e);
		}
		
		if ( null != pathDeep.getParent().toFile().list() && pathDeep.getParent().toFile().list().length == 0 )
			ctrl = org.apache.commons.io.FileUtils.deleteQuietly( pathDeep.getParent().toFile() );
		
		log.info("FINE FilesStorageServiceImpl.delete filename: {}", filename);
		
		return ctrl;
		
	}

	private Path searchRecursivePath(Path path, int deep) {
		Path pathTmp = path;
		for (int i = 0; i < deep; i++) {
			pathTmp = pathTmp.getParent();
		}
		return pathTmp;
	}

//	@Override
//	public void deleteAll() {
//		FileSystemUtils.deleteRecursively(uploadPath.toFile());
//	}
//
//	@Override
//	public Stream<Path> loadAll() {
//		try {
//			return Files.walk(this.uploadPath, 1).filter(path -> !path.equals(this.uploadPath)).map(this.uploadPath::relativize);
//		} catch (IOException e) {
//			throw new RuntimeException("Could not load the files!");
//		}
//	}
//	
//	@Override
//	public List<String> listFromPath(String pathName) {
//		
//		Path filePath = uploadPath.resolve(pathName);
//		
//		log.info("FilesStorageServiceImpl.loadFromPath file: {}", filePath);
//		
//		try {
//			
//			List<String> stream = Files.walk(filePath, FileVisitOption.FOLLOW_LINKS)
//					   .filter(Files::isRegularFile)
//					   .map(elem -> elem.toFile().getName())
//					   .collect(Collectors.toList())
//	                   ;
//
//			return stream;
//		} catch (IOException e) {
//			throw new FileNotFoundException("FilesStorageServiceImpl - Could not load the files!");
//		}
//		
//	}

}