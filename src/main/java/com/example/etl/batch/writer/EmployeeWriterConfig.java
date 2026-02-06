package com.example.etl.batch.writer;

import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.etl.entity.Employee;
import com.example.etl.repository.EmployeeRepository;

@Configuration
public class EmployeeWriterConfig {

    @Bean
    public RepositoryItemWriter<Employee> writer(EmployeeRepository repo) {

        RepositoryItemWriter<Employee> writer = new RepositoryItemWriter<>();
        writer.setRepository(repo);
        writer.setMethodName("save");

        return writer;
    }
}
