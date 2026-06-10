//package my.maven.project.applicazioni.services.utils;
//
//import org.apache.commons.io.FileUtils;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.core.io.FileSystemResource;
//import org.springframework.stereotype.Component;
//import org.springframework.web.multipart.MultipartFile;
//
//import my.maven.project.applicazioni.entity.Applicazione;
//import my.maven.project.applicazioni.exceptions.AutoDetectionException;
//import my.maven.project.applicazioni.exceptions.IOFileException;
//
//import java.io.File;
//import java.io.IOException;
//
///**
// * Created by steccothal
// * on Saturday 23 January 2021
// * at 1:51 PM
// */
//@Component
//public class FileIOUtils {
//
//  @Value("${packages.filesystem.base.path}")
//  private String PACKAGES_FILESYSTEM_BASE_LOCATION;
//
//  public void deleteSingleFile(Applicazione packageInfo) {
//    String absolutePath = composeAbsoluteLocalPath(packageInfo.getPath());
//    FileUtils.deleteQuietly(new File(absolutePath));
//  }
//
//  public void deletePackageList(Iterable<Applicazione> packages) {
//    packages.forEach(packageInfo -> {
//      deleteSingleFile(packageInfo);
//    });
//  }
//
//  public void savePackageFile(String appName, String version, String fileName, byte[] file, PackageUtils packageUtils, Long terminalTypeId) throws IOFileException {
//    try {
//      String localRelativePath = packageUtils.composeLocalRelativePath(appName, terminalTypeId, version, fileName);
//      FileUtils.writeByteArrayToFile(new File(composeAbsoluteLocalPath(localRelativePath)), file);
//    } catch (Exception e) {
//      throw new IOFileException("can't write file", appName, version);
//    }
//  }
//
//  public byte[] getMultipartFileBytes(MultipartFile file) throws AutoDetectionException {
//    try {
//      return file.getBytes();
//    } catch (IOException e) {
//      throw new AutoDetectionException("Invalid file", "", "");
//    }
//  }
//
//  public byte[] loadPackageFile(Applicazione packageInfo) throws IOFileException {
//    byte[] file;
//
//    try {
//      String absolutePath = composeAbsoluteLocalPath(packageInfo.getPath());
//      file = FileUtils.readFileToByteArray(new File(absolutePath));
//    } catch (Exception e) {
//      throw new IOFileException("can't read file", packageInfo.getAppName(), packageInfo.getVersionName());
//    }
//
//    return file;
//  }
//
//  public FileSystemResource loadPackageFileResource(Applicazione packageInfo) throws IOFileException {
//    File file;
//
//    try {
//      String absolutePath = composeAbsoluteLocalPath(packageInfo.getPath());
//      file = new File(absolutePath);
//      if(!file.exists() || !file.isFile()){
//        throw new Exception();
//      }
//    } catch (Exception e) {
//      throw new IOFileException("can't read file", packageInfo.getAppName(), packageInfo.getVersionName());
//    }
//
//    return new FileSystemResource(file);
//  }
//
//  public String composeAbsoluteLocalPath(String relativeLocalPath) {
//    return String.format("%s%s%s", PACKAGES_FILESYSTEM_BASE_LOCATION, File.separator, relativeLocalPath);
//  }
//}
