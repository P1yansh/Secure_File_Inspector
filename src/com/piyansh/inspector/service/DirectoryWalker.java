package com.piyansh.inspector.service;

import com.piyansh.inspector.util.Config;

import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class DirectoryWalker {

    public List<Path> collectScannableFiles(Path rootPath) {
        List<Path> pathList = new ArrayList<>();

        File rootFile = rootPath.toFile();

        if (rootFile.exists()) {
            walk(rootFile, pathList);
        } else {
            System.out.println("Error: Folder does not exist!");
        }

        return pathList;
    }

    private void walk(File currentFolder, List<Path> list) {

        File[] files = currentFolder.listFiles();

        if (files == null)
            return;

        for (File file : files) {
            if (file.isDirectory()) {
                if (!Config.IGNORED_DIRECTORIES.contains(file.getName())) {
                    walk(file, list);
                }
            } else {
                if (isAllowed(file.getName())) {
                    list.add(file.toPath());
                }
            }
        }
    }

    private boolean isAllowed(String name) {
        for (String ext : Config.SCANNABLE_EXTENSIONS) {
            if (name.endsWith(ext)) {
                return true;
            }
        }
        return false;
    }
}