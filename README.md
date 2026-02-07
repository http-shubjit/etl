Step 1: Prepare the Data Files
Create these files in your

File 1: C:\employee.csv

id,name,salary
1,John Doe,55000
2,Jane Smith,62000
3,Bob Johnson,48500
4,Alice Williams,75000

File 2: C:\expense.xml

<expenses>
    <expenseRecord>
        <empId>100</empId>
        <expense>45.50</expense>
        <purchaseItem>Office Supplies</purchaseItem>
    </expenseRecord>
    <expenseRecord>
        <empId>101</empId>
        <expense>1200.00</expense>
        <purchaseItem>Laptop</purchaseItem>
    </expenseRecord>
</expenses>

Step 2: Setup and Launch
Open  VS Code Terminal) and run:
git clone git@github.com:http-shubjit/etl.git
cd etl
Run the application:

Step 3: Initial Database Check
Open your browser to: http://localhost:8080/h2-console/
Run the following queries to confirm the tables are empty or check existing data:
SELECT * FROM Employee;
SELECT * FROM EmployeeExpense;

Step 4: Upload and Process
Navigate to: http://localhost:8080/
Click Browse and select C:\employee.csv.
Click Upload/Submit.
Repeat the process for C:\expense.xml.

Step 5: Final Verification
Return to the H2 Console (http://localhost:8080/h2-console/) and re-run your SELECT queries:
SELECT * FROM Employee;
SELECT * FROM EmployeeExpense;
