package com.piyansh.inspector.model;

import java.nio.file.Path;

public class ScanResult {
    public Path filePath;
    public int lineNumber;
    public String threatType;
    public String matchedContent;

    public ScanResult(Path filePath, int lineNumber, String threatType, String matchedContent) {
        this.filePath = filePath;
        this.lineNumber = lineNumber;
        this.threatType = threatType;
        this.matchedContent = matchedContent;
    }

    @Override
    public String toString() {
        return "File: " + filePath.getFileName() + " | Line: " + lineNumber + " | Type: " + threatType + " | Match: " + matchedContent;
    }
}