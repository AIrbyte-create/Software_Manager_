package com.example.software_manager.io;

import com.example.software_manager.pojos.Creative_Software;
import com.example.software_manager.pojos.Programming_Software;
import com.example.software_manager.pojos.Software;
import javafx.collections.ObservableList;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileAccess {
    private static final Path FILE_PATH = Path.of(
            System.getProperty("user.dir"),
            "src",
            "main",
            "resources",
            "data",
            "data.csv"
    );

    public static List<Software> loadAllSoftware() {
        List<Software> softwares = new ArrayList<>();

        try {
            FileReader fr = new FileReader(FILE_PATH.toFile());
            BufferedReader br = new BufferedReader(fr);
            br.readLine();
            String csvLine;
            while ((csvLine = br.readLine()) != null) {
                String words[] = csvLine.split(";");
                if (words[0].startsWith("Crea")) {
                    Creative_Software creativeSoftware = new Creative_Software(csvLine);
                    softwares.add(creativeSoftware);
                }

                if (words[0].startsWith("Pro")) {
                    Programming_Software programmingSoftware = new Programming_Software(csvLine);
                    softwares.add(programmingSoftware);
                }

                if (words[0].startsWith("soft")) {
                    Software software = new Software(csvLine);
                    softwares.add(software);
                }

            }


        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return  softwares;

    }


    public static void main(String[] args) {
        FileAccess fileAccess = new FileAccess();
        List<Software> test = new ArrayList<>();
        test = FileAccess.loadAllSoftware();

        System.out.println(test.get(0).toString());
        System.out.println(test.get(1).toString());
        System.out.println(test.get(2).toString());

    }
    public static void writeSoftware(ObservableList<Software> softwares) {

        try {
            BufferedWriter bw = Files.newBufferedWriter(FILE_PATH);

            for (Software software : softwares) {
                // Debug
                System.out.println(software);
                bw.write(software.toFileString());
                System.out.println(software.toFileString()); //TODO ausgeben funktioniert, aber in die File schreiben nicht (kommt leer an)
                bw.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}


