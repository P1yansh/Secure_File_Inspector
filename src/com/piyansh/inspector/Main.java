package com.piyansh.inspector;

import com.piyansh.inspector.model.ScanResult;
import com.piyansh.inspector.service.DirectoryWalker;
import com.piyansh.inspector.service.FileManager;
import com.piyansh.inspector.service.PatternEngine;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DirectoryWalker walker = new DirectoryWalker();
        PatternEngine engine = new PatternEngine();
        FileManager manager = new FileManager();

        List<ScanResult> allResults = new ArrayList<>();

        System.out.println("=== FILE INSPECTOR ===");

        System.out.print("Enter folder path to scan: ");
        String inputPath = scanner.nextLine();
        Path startPath = Paths.get(inputPath);

        System.out.println("Searching for files...");
        List<Path> filesToScan = walker.collectScannableFiles(startPath);
        System.out.println("Found " + filesToScan.size() + " files.");

        System.out.println("Scanning contents...");
        for (Path file : filesToScan) {
            List<ScanResult> results = engine.scanFile(file.toFile());
            allResults.addAll(results);
        }

        System.out.println("\n--- SCAN RESULTS ---");
        if (allResults.isEmpty()) {
            System.out.println("No threats found. Clean!");
        } else {
            for (ScanResult result : allResults) {
                System.out.println(result);
            }

            manager.saveReport(allResults, "ScanReport.txt");
            System.out.println("\nReport saved to 'ScanReport.txt'.");
        }

        scanner.close();
    }
}