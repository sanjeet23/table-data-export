package org.example.tabledataexport.service;

import org.example.tabledataexport.entity.DocumentMaster;
import org.example.tabledataexport.repository.DocumentMasterRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

@Service
public class ExportService {

    private final DocumentMasterRepository repository;

    @Value("${export.file.path}")
    private String exportPath;

    @Value("${export.file.name}")
    private String baseFileName;

    public ExportService(DocumentMasterRepository repository) {
        this.repository = repository;
    }

    public void exportToFile() {

        List<DocumentMaster> documents = repository.findAll();

        String filePath = generateFilePath();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {

            for (DocumentMaster doc : documents) {

                String line =
                        doc.getId() + "," +
                                doc.getActivityName() + "," +
                                doc.getTemplateName() + "," +
                                doc.getTemplateNameCode();

                writer.write(line);
                writer.newLine();
            }

            System.out.println("Data written to file: " + filePath);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String generateFilePath() {

        File directory = new File(exportPath);

        if (!directory.exists()) {
            directory.mkdirs();
        }

        String fileName = baseFileName + ".txt";

        File file = new File(directory, fileName);

        int counter = 1;

        while (file.exists()) {

            fileName = baseFileName + "_" + counter + ".txt";

            file = new File(directory, fileName);

            counter++;
        }

        return file.getAbsolutePath();
    }
}