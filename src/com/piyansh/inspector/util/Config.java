package com.piyansh.inspector.util;

import java.util.Set;
import java.util.HashSet;
import java.util.Arrays;
import java.util.regex.Pattern;

public class Config {

    public static final Set<String> IGNORED_DIRECTORIES = new HashSet<>(Arrays.asList(
        ".git", ".svn", "node_modules", "target", "build", ".idea", ".class"
    ));

    public static final Set<String> SCANNABLE_EXTENSIONS = new HashSet<>(Arrays.asList(
        ".txt", ".java", ".py", ".js", ".html", ".xml", ".json", ".md", ".log"
    ));

    public static final Pattern EMAIL_PATTERN = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}");
    
    public static final Pattern PHONE_PATTERN = Pattern.compile("\\d{3}[-.\\s]\\d{3}[-.\\s]\\d{4}");

    public static final Pattern SHELL_COMMAND_PATTERN = Pattern.compile("cmd\\.exe|powershell|/bin/sh|exec\\(");
    
    public static final Pattern EVAL_PATTERN = Pattern.compile("eval\\(|base64_decode\\(");

    public static final String THREAT_EMAIL = "Email Address";
    public static final String THREAT_PHONE = "Phone Number";
    public static final String THREAT_SHELL = "Shell Command";
    public static final String THREAT_EVAL = "Code Eval";
}