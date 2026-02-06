package com.example.etl.batch.processor;


import com.example.etl.entity.EmployeeExpense;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class ExpenseProcessor implements ItemProcessor<EmployeeExpense, EmployeeExpense> {

    @Override
    public EmployeeExpense process(EmployeeExpense item) throws Exception {
        if (item.getPurchaseItem() != null) {
            item.setPurchaseItem(item.getPurchaseItem().trim().toUpperCase());
        }

        return item;
    }
}
