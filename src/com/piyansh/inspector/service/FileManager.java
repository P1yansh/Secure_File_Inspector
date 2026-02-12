package com.piyansh.inspector.service;

import com.piyansh.inspector.model.ScanResult;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class FileManager {

    public void saveReport(List<ScanResult> results, String outputFileName) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFileName))) {

            writer.write("=== SECURITY SCAN REPORT ===\n");
            writer.write("Total Threats Found: " + results.size() + "\n\n");

            for (ScanResult result : results) {
                writer.write(result.toString());
                writer.write("\n");
            }

            System.out.println("Report saved successfully to: " + outputFileName);

        } catch (IOException e) {
            System.out.println("Error writing report: " + e.getMessage());
        }
    }

    public boolean deleteFile(String filePath) {
        File file = new File(filePath);

        if (!file.exists()) {
            System.out.println("Error: File not found.");
            return false;
        }

        if (file.delete()) {
            System.out.println("Deleted: " + file.getName());
            return true;
        } else {
            System.out.println("Failed to delete: " + file.getName() + " (Permission denied?)");
            return false;
        }
    }
}