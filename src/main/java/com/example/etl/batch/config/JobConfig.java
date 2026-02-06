package com.example.etl.batch.config;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.xml.StaxEventItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import com.example.etl.entity.Employee;
import com.example.etl.entity.EmployeeExpense;


@Configuration
public class JobConfig {


    @Bean
public Step csvStep(JobRepository jobRepository, PlatformTransactionManager txManager,
        ItemReader<Employee> reader, ItemProcessor<Employee, Employee> processor, ItemWriter<Employee> writer) {

    return new StepBuilder("csvSep", jobRepository)
                .<Employee, Employee>chunk(100,txManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }

    @Bean
    public Step xmlStep(JobRepository jobRepository,
            PlatformTransactionManager txManager,
            StaxEventItemReader<EmployeeExpense> xmlReader,
            ItemProcessor<EmployeeExpense, EmployeeExpense> expenseProcessor,
            ItemWriter<EmployeeExpense> jpaWriter) {

        return new StepBuilder("xmlStep", jobRepository)
                .<EmployeeExpense, EmployeeExpense>chunk(10, txManager)
                .reader(xmlReader)
                .processor(expenseProcessor)
                .writer(jpaWriter)
                .build();
    }
 @Bean
 public Job csvJob(JobRepository jobRepository, Step csvStep) {
     return new JobBuilder("csvJob", jobRepository)
             .start(csvStep)
             .build();
 }
    
 @Bean
 public Job xmlJob(JobRepository jobRepository, Step xmlStep) {
     return new JobBuilder("xmlJob", jobRepository)
             .start(xmlStep)
             .build();
 }

}
