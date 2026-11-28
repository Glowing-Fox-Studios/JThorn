package com.isthisalis.jthorn.coreutil;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class IO {

  public static Path[] scanned;


    /**
     * Scans project to find files.
     * @return Files paths.
     */
  public static Path[] scan(String dir) {
   Path path = Path.of(dir);


   try(Stream<Path> filePaths = Files.walk(path)) {
      
      scanned =  filePaths.filter(p ->  {
        return p.getFileName().toString().endsWith(".jth") && !hasHiddenSegments(p);
        }).toArray(Path[]::new);

      return scanned;
   } catch(IOException e) {
      System.err.println("ERROR: "+e);
      return new Path[0];
     }
  }


    /**
     * Loads file from path.
     * @return File source as String.
     */
  public static RawFile load(Path path) {
    try {
      byte[] source = Files.readAllBytes(path);
      return new RawFile(path, source);

    } catch(IOException e) {
      System.out.println("ERROR:"+e);
      return new RawFile(path, null);
    } 
  }


  public static void write(Path path, String source) {
    if(!Files.exists(path)) {
      try {
        Files.createFile(path);
      }
      catch(IOException e) {
        System.out.println("ERROR: "+e);
      } 
    }
    try {
      Files.writeString(path, source);
    } catch (IOException e) {
      System.out.println("ERROR: "+e);
    }
    
  }


  private static boolean hasHiddenSegments(Path path) { for(Path segment : path ) { if(segment.toString().startsWith(".")) { return true; } } return false; }
  public static String getFileName(Path path) {
    int dot = path.getFileName().toString().lastIndexOf('.');
    return dot > 0 ? path.getFileName().toString().substring(0, dot) : path.getFileName().toString();
  }
}
