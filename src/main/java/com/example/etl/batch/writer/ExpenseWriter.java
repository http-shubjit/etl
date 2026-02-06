package com.example.etl.batch.writer;
import com.example.etl.entity.EmployeeExpense;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.batch.item.database.JpaItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class ExpenseWriter {

    @Bean
    public JpaItemWriter<EmployeeExpense> jpaWriter(EntityManagerFactory entityManagerFactory) {
        JpaItemWriter<EmployeeExpense> writer = new JpaItemWriter<>();
        writer.setEntityManagerFactory(entityManagerFactory);
        return writer;
    }
}