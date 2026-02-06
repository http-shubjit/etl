package com.example.etl.controller;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/upload")
public class FileUploadController {

    private final JobLauncher jobLauncher;
    private final Job csvJob;
    private final Job xmlJob;

public FileUploadController(JobLauncher jobLauncher, Job csvJob, Job xmlJob)
{
    this.jobLauncher = jobLauncher;
    this.csvJob = csvJob;
    this.xmlJob = xmlJob;
}

    @PostMapping
    public ResponseEntity<String> upload(@RequestParam("file") MultipartFile file) throws Exception {

        Path path = Paths.get("uploads/" + file.getOriginalFilename());
        String fileName = file.getOriginalFilename();
        String fileExtension = "";
        if (fileName != null && fileName.contains(".")) {
            fileExtension = fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
        }
        System.out.println("User uploaded a " + fileExtension + " file.");
        
        Files.createDirectories(path.getParent());
        Files.write(path, file.getBytes());
        JobParameters params = new JobParametersBuilder()
                .addString("filePath", path.toString())
                .addLong("time", System.currentTimeMillis())
                .toJobParameters();
        if (fileExtension.equals("csv")) {
            jobLauncher.run(csvJob, params);
        } else if (fileExtension.equals("xml")) {
            jobLauncher.run(xmlJob, params);
        }

        return ResponseEntity.ok("File type detected: " + fileExtension);      
    }
}
