package com.ryderbelserion.fusion.files.types;

import com.ryderbelserion.fusion.files.FileManager;
import com.ryderbelserion.fusion.files.interfaces.AbstractCustomFile;
import com.ryderbelserion.fusion.files.objects.FileData;
import org.jspecify.annotations.NullMarked;
import java.io.IOException;
import java.nio.file.Files;

@NullMarked
public class LogCustomFile extends AbstractCustomFile<LogCustomFile, Object> {

    public LogCustomFile(final FileManager fileManager, final FileData fileData) {
        super(fileManager, fileData);
    }

    @Override
    public LogCustomFile loadConfig() throws IOException {
        if (Files.exists(this.path)) {
            return this;
        }

        Files.createFile(this.path);

        return this;
    }

    @Override
    public void saveConfig(final String content) {
        if (content.isEmpty()) {
            saveConfig();

            return;
        }

        this.fileManager.compressFile(this.path, content);
    }

    @Override
    public void saveConfig() {
        this.fileManager.compressFile(this.path);
    }
}