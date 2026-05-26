package com.leydisystems.proyectoarchivos.utilidades;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileService {
    // Save product in txt file
    public static void saveProduct(String data) throws IOException {
        try {
            // Path to Documents folder
            String path = System.getProperty("user.home")
                    + "\\Desktop\\hardwareStoreInventory.txt";

            BufferedWriter bufferedWriter =
                    new BufferedWriter(
                            new FileWriter(
                                    path,
                                    true
                            )
                    );

            // Write data
            bufferedWriter.write(data);

            // New line
            bufferedWriter.newLine();

            // Close file
            bufferedWriter.close();

            System.out.println("File saved successfully");

        } catch (IOException e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }
}
