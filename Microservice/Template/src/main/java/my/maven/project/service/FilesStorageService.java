package my.maven.project.service;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

/**
 * 
 * @author andrea
 *
 */
public interface FilesStorageService {
	
  public void init();

  public String save(String type, String id, MultipartFile file) throws IOException;

  public Resource load(String filename);

  public void deleteAll();

  public Stream<Path> loadAll();

  public List<String> listFromPath(String pathName);

}