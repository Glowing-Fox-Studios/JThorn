package com.isthisalis.jthorn.coreutil;

public final class Processor {

    public static CompiledFile process(RawFile source) {
      return new CompiledFile(source.path(), new String(source.source()));
    }

    public static CompiledFile[] process(RawFile[] source) {
      CompiledFile[] compiledFiles = new CompiledFile[source.length];
      return compiledFiles;
    }

}
