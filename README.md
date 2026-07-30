  # CSV Data Cleaner & Report Generator 

A java command line tool that cleans messy sales data and generates a summary 
business report, built to mirror the kind of data cleaning and reporting work done. 

## The problem 
Sales and order data exported from a different system is rarely consistent. A single data set might have: 
- Inconsistent name/ date formatting
- Accidental duplicate entries
- Extra whitespace from manual entry or export

If left unaddressed, this kind of mess leads to incorrect totals, broken reports and decisions based on bad data
This tool takes raw CSV and turns it into something reliable, while being transparent about what was wrong in the first place. 

## What it does 
1. **Reads** a raw sales CSV
2. **Cleans** each record:
- Trims stray whitespace
- Standardises name/region casing (`john smith` → `John Smith`)
- Standardises 3 different date formats into consistent format
- Flags missing values as 'MISSING' rather than silently dropping them or guessing them.

3. **Removes Duplicate records** (matched on all fields except order ID, after cleaning,
      so a duplicate isn't missed just because of casing difference)
     
4. **Generates a summary report**:
   -Total Revenue and average order value
   - Order count by region
   - A full data quality breakdown: how many rows had missing customer names, products, quantities, prices, or invalid dates
5. **Writes the cleaned data** back out to a new CSV, ready for further use


## Why this approach 
Rather than silently "fixing " bad data , this tool makes data quality issues visible. 
Missing values are flagged, not deleted or defaulted to 0. Surfacing the problem  and 
how often it occurs, is closer to what a real stakeholder actually needs to know.

## Before / After examples 
** Raw input (`sales_data.csv`): ** 
```
1002, Jane Doe ,Widget B,3,25.50,15/01/2024,South
1005,john smith,Widget A,5,10.99,2024-01-15,North
```
**Cleaned output (`cleaned_sales_data.csv`):**
```
1002,Jane Doe,Widget B,3,25.50,2024-01-15,South
```
(Row 1005 is removed entirely, it's a duplicate of order 1001 once casing and whitespace are standardised.)


## Sample report output 
```
=== SUMMARY REPORT ===
Total revenue (valid orders only): £1972.10
Average order value: £46.95
Valid orders used in revenue calc: 42 / 50
 
Orders by region:
 West: 11
 South: 13
 North: 14
 East: 12
 
Data quality issues:
 Missing customer name: 1
 Missing product: 3
 Missing quantity: 7
 Missing price: 1
 Invalid dates: 0
======================
```


## Tech Stack 
Plain Java(no external libraries ) ,  `java.io` for file reading/writing,  `java.time` for robust date parsing
and `java.util` collections (`List`, `Map`, `HashSet`) for data handling and deduplication.


## Project Structure 
```
CsvDataCleaner/
├── Main.java              - orchestrates the pipeline
├── CsvRecord.java          - data model for one row
├── DataCleaner.java        - cleaning, standardisation, deduplication logic
├── ReportGenerator.java     - summary statistics and data quality reporting
├── CsvWriter.java          - exports cleaned data to CSV
└── data/
    ├── sales_data.csv          - sample raw input
    └── cleaned_sales_data.csv  - generated cleaned output
```

## How to run  
```
javac Main.java CsvRecord.java DataCleaner.java ReportGenerator.java CsvWriter.java
java Main
```

## Planned Improvements

- Simple chart/visualisation of revenue by region
- Command-line argument for the input file path (instead of a hardcoded path)
- Unit tests for the cleaning logic
 
