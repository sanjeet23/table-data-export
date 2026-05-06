package org.example.tabledataexport.runner;

import org.example.tabledataexport.service.ExportService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AppRunner implements CommandLineRunner {

    private final ExportService exportService;

    public AppRunner(ExportService exportService) {
        this.exportService = exportService;
    }

    @Override
    public void run(String... args) {
        exportService.exportToFile();
    }
}
