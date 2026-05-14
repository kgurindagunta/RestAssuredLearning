package com.utils;

import lombok.SneakyThrows;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

public final class APIUtils {

    private APIUtils(){

    }

    @SneakyThrows
    public static String readJsonAsString(String filepath)  {
        return new String(Files.readAllBytes(Paths.get(filepath)));
       // Files.readAllBytes();
    }


    public static void getJson() throws IOException {
        Files.write(Paths.get(System.getProperty("user.dir")+"/test"), Arrays.asList("Kiran","Gurindagunta"));
    }

}
