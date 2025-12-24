package com.cgvsu;

import com.cgvsu.model.Model;
import com.cgvsu.objreader.ObjReader;
import com.cgvsu.objwriter.ObjWriter;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {

    public static void main(String[] args) throws IOException {

        Path fileName;
        try {
            fileName = Path.of(Main.class.getClassLoader().getResource("models/caracal_cube.obj").toURI());
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }

        String fileContent = Files.readString(fileName);

        Model model = ObjReader.read(fileContent);

        String objText = ObjWriter.write(model);
        Files.writeString(Path.of("file_out.obj"), objText);
    }
}
