package com.isthisalis.jthorn.coreutil;

import java.nio.file.Path;

public record CompiledFile(Path path, String source) {

    @Override
  public String toString() {
    return new String("Path: "+path.toString()+" Source: \n"+source);
  }
}
