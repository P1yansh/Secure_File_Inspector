package com.piyansh.inspector.service;
import com.piyansh.inspector.model.ScanResult;
import com.piyansh.inspector.util.Config;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PatternEngine {

    public List<ScanResult> scanFile(File file) {
        List<ScanResult> results = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                checkPattern(file, lineNumber, line, Config.EMAIL_PATTERN, "Email Address", results);
                checkPattern(file, lineNumber, line, Config.PHONE_PATTERN, "Phone Number", results);
                checkPattern(file, lineNumber, line, Config.SHELL_COMMAND_PATTERN, "Shell Command", results);
                checkPattern(file, lineNumber, line, Config.EVAL_PATTERN, "Dangerous Code", results);
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + file.getName());
        }

        return results;
    }

    private void checkPattern(File file, int lineNum, String lineText, Pattern pattern, String threatName,
            List<ScanResult> list) {
        Matcher matcher = pattern.matcher(lineText);
        while (matcher.find()) {
            String foundText = matcher.group();
            ScanResult result = new ScanResult(file.toPath(), lineNum, threatName, foundText);
            list.add(result);
        }
    }
}