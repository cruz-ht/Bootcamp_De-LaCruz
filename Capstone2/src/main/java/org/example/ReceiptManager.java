package org.example;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.format.DateTimeFormatter;

public class ReceiptManager {
    public void saveReceipt(Order order) {
        DateTimeFormatter fileFormat = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String fileName = "receipts/" + order.getOrderTime().format(fileFormat) + ".txt";

        //CREATES RECEIPTS FOLDER for me
        new File("receipts").mkdirs();

        try {
            FileWriter fileWriter = new FileWriter(fileName, StandardCharsets.UTF_8);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            bufferedWriter.write(order.getDetails());

            bufferedWriter.close();
            System.out.println("\nReceipt saved: " + fileName);
        } catch (IOException ex) {
            System.out.println("Could not save the receipt.");
        }
    }
}
