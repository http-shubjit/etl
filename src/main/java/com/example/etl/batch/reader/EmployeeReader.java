package com.example.etl.batch.reader;

import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;

import com.example.etl.entity.Employee;

@Configuration
public class EmployeeReader {

@Bean
@StepScope
public FlatFileItemReader<Employee> reader(
        @Value("#{jobParameters['filePath']}") String filePath) {

    return new FlatFileItemReaderBuilder<Employee>()
            .name("employeeReader")
            .resource(new FileSystemResource(filePath))
            .delimited()
            .delimiter(",")
            .names("id", "name", "salary")
            .targetType(Employee.class)
            .linesToSkip(1)
            .build();
}

}
