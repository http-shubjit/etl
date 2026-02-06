package com.example.etl.batch.reader;

import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.item.xml.StaxEventItemReader;
import org.springframework.batch.item.xml.builder.StaxEventItemReaderBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.FileSystemResource;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.stereotype.Component;

import com.example.etl.entity.EmployeeExpense;

@Component
public class ExpenseXmlReader {

    @Bean
    @StepScope
    public StaxEventItemReader<EmployeeExpense> xmlReader(@Value("#{jobParameters['filePath']}") String path) {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setClassesToBeBound(EmployeeExpense.class);

        return new StaxEventItemReaderBuilder<EmployeeExpense>()
                .name("expenseXmlReader")
                .resource(new FileSystemResource(path))
                .addFragmentRootElements("expenseRecord")
                .unmarshaller(marshaller)
                .build();
    }
}